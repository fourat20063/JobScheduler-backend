package io.adad.schedulerModule.adapter.scheduler.quartz;

import io.adad.schedulerModule.database.JobHistoryEntity;
import io.adad.schedulerModule.database.JobHistoryRepository;
import io.adad.schedulerModule.database.JobMetadata;
import io.adad.schedulerModule.database.JobMetadataRepository;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.domain.JobDisplay;
import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.*;
import org.quartz.*;
import org.quartz.impl.matchers.GroupMatcher;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Profile("quartz")
@Component
public class QuartzSchedulerAdapter implements JobSchedulerPort, JobSchedulerHistoryPort {
    private final Scheduler scheduler;
    private final JobHistoryRepository jobHistoryRepository;
    private final JobMetadataRepository jobMetadataRepository;
    private final ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;
    private final DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort;

    public QuartzSchedulerAdapter(Scheduler scheduler, 
                                JobHistoryRepository jobHistoryRepository,
                                JobMetadataRepository jobMetadataRepository,
                                  ScheduledJobsRepositoryPort scheduledJobsRepositoryPort
                                  , DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort) {

        this.scheduler = scheduler;
        this.jobHistoryRepository = jobHistoryRepository;
        this.jobMetadataRepository = jobMetadataRepository;
        this.scheduledJobsRepositoryPort = scheduledJobsRepositoryPort;
        this.deletedScheduledJobsRepositoryPort = deletedScheduledJobsRepositoryPort;
    }

    @Override
    public void schedule(JobDTO jobDTO) {
        try {
            JobDetail jobDetail = createJobDetail(jobDTO);
            Trigger trigger = createTrigger(jobDTO);
            scheduler.scheduleJob(jobDetail, trigger);
        } catch (SchedulerException e) {
            throw new RuntimeException("Failed to schedule job", e);
        }
    }

    @Override
    public void updateJob(JobDTO jobDTO) {
        try {
            TriggerKey triggerKey = new TriggerKey(jobDTO.getJobName() + "Trigger", "default");
            Trigger newTrigger = createTrigger(jobDTO);
            scheduler.rescheduleJob(triggerKey, newTrigger);
        } catch (SchedulerException e) {
            throw new RuntimeException("Failed to update job schedule", e);
        }
    }

    @Override
    public void deleteSchedule(String jobName) {
        try {
            JobKey jobKey = new JobKey(jobName, "default");
            scheduler.deleteJob(jobKey);
        } catch (SchedulerException e) {
            throw new RuntimeException("Failed to delete job", e);
        }
    }

    @Override
    public void triggerJob(String jobName) {
        try {
            JobKey jobKey = JobKey.jobKey(jobName, "default");
            JobDataMap dataMap = new JobDataMap();
            dataMap.put("manualTrigger", true);
            scheduler.triggerJob(jobKey, dataMap);
        } catch (SchedulerException e) {
            throw new RuntimeException("Failed to trigger job: " + jobName, e);
        }
    }

    @Override
    public List<JobDisplay> getAllJobDisplays() {
        try {
            List<JobDisplay> jobDisplays = new ArrayList<>();
            List<String> jobGroupNames = scheduler.getJobGroupNames();
            
            for (String groupName : jobGroupNames) {
                Set<JobKey> jobKeys = scheduler.getJobKeys(GroupMatcher.jobGroupEquals(groupName));
                
                for (JobKey jobKey : jobKeys) {

                    List<? extends Trigger> triggers = scheduler.getTriggersOfJob(jobKey);
                    
                    if (!triggers.isEmpty()) {
                        Trigger trigger = triggers.get(0);
                        if (trigger instanceof CronTrigger) {

                            // Get the job metadata
                            JobMetadata jobMetadata = jobMetadataRepository.findByJobName(jobKey.getName())
                                .orElse(null);
                            
                            if (jobMetadata != null) {
                                JobDTO jobDTO = new JobDTO(
                                    jobMetadata.getJobName(),
                                    jobMetadata.getCronExpression(),
                                    jobMetadata.getUrl(),
                                    jobMetadata.getVersion()
                                );
                                
                                // Get next fire time
                                ZonedDateTime nextFireTime = null;
                                if (trigger.getNextFireTime() != null) {
                                    nextFireTime = trigger.getNextFireTime().toInstant()
                                        .atZone(ZoneId.systemDefault());
                                }
                                
                                jobDisplays.add(new JobDisplay(jobDTO, ZoneId.systemDefault().toString(), nextFireTime));
                            }
                        }
                    }
                }
            }
            
            return jobDisplays;
        } catch (SchedulerException e) {
            throw new RuntimeException("Failed to get all job displays", e);
        }
    }

    @Override
    @Transactional
    public void reschedule(String jobName) {
        // Check if the job exists in JobMetadata
        if (scheduledJobsRepositoryPort.findByName(jobName).isPresent()) {
            throw new IllegalArgumentException("Job with name '" + jobName + "' already exists in JobMetadata.");
        }

        // Retrieve the job from DeletedJob table
        Optional<JobDTO> deletedJobOptional = deletedScheduledJobsRepositoryPort.findDeletedJobByJobName(jobName);

        if (deletedJobOptional.isEmpty()) {
            throw new IllegalArgumentException("Job with name '" + jobName + "' not found in DeletedJob table.");
        }

        JobDTO deletedJob = deletedJobOptional.get();

        try {
            // Schedule the job
            JobDetail jobDetail = createJobDetail(deletedJob);
            Trigger trigger = createTrigger(deletedJob);
            scheduler.scheduleJob(jobDetail, trigger);

            // Save the job to JobMetadata
            scheduledJobsRepositoryPort.create(deletedJob);

            // Delete the job from DeletedJob table
            deletedScheduledJobsRepositoryPort.deleteDeletedJob(jobName);
        } catch (SchedulerException e) {
            throw new RuntimeException("Failed to reschedule job: " + jobName, e);
        }
    }

    @Override
    public List<JobHistory> getAllJobHistory() {
        return jobHistoryRepository.findAll().stream()
                .map(this::mapToJobHistory)
                .collect(Collectors.toList());
    }

    @Override
    public List<JobHistory> getJobHistoryByName(String name) {
        return jobHistoryRepository.findByJobName(name).stream()
                .map(this::mapToJobHistory)
                .collect(Collectors.toList());
    }

    @Override
    public List<JobHistory> getJobHistoryByState(String state) {
        return jobHistoryRepository.findByState(state).stream()
                .map(this::mapToJobHistory)
                .collect(Collectors.toList());
    }
    @Override
    public List<JobHistory> getLastJobsHistory() {
        List<JobHistory> allHistory = getAllJobHistory();
        allHistory.sort((a, b) -> b.getRunnedAt().compareTo(a.getRunnedAt()));
        return allHistory.stream().limit(10).collect(Collectors.toList());
    }

    private JobHistory mapToJobHistory(JobHistoryEntity entity) {
        return new JobHistory(
                entity.getId(),
                entity.getJobName(),
                entity.getRunnedAt(),
                entity.getState(),
                entity.getExceptionMessage(),
                entity.getStackTrace(),
                entity.getTriggerType()
        );
    }

    private JobDetail createJobDetail(JobDTO jobDTO) {
        return JobBuilder.newJob(HttpJobAdapter.class)
            .withIdentity(jobDTO.getJobName(), "default")
            .build();
    }

    private Trigger createTrigger(JobDTO jobDTO) {
        return TriggerBuilder.newTrigger()
            .withIdentity(jobDTO.getJobName() + "Trigger", "default")
            .withSchedule(CronScheduleBuilder.cronSchedule(jobDTO.getCronExpression()))
            .build();
    }
}