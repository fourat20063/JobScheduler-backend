package io.adad.schedulerModule.adapter.scheduler.jobrunr;



import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.domain.JobDisplay;
import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.*;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.jobrunr.jobs.Job;
import org.jobrunr.jobs.JobDetails;
import org.jobrunr.jobs.JobParameter;
import org.jobrunr.jobs.RecurringJob;
import org.jobrunr.jobs.states.StateName;
import org.jobrunr.scheduling.JobScheduler;
import org.jobrunr.storage.PageRequest;
import org.jobrunr.storage.StorageProvider;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;


import java.lang.reflect.Field;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Component
@Profile("jobrunr")
@Slf4j
public class JobRunrSchedulerAdapter implements JobSchedulerPort, JobSchedulerHistoryPort {
    private final JobScheduler jobScheduler;
    private final StorageProvider storageProvider;
    private final ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;

    private final DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort ;

    public JobRunrSchedulerAdapter(JobScheduler jobScheduler, StorageProvider storageProvider, ScheduledJobsRepositoryPort scheduledJobsRepositoryPort,DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort) {
        this.jobScheduler = jobScheduler;
        this.storageProvider = storageProvider;
        this.scheduledJobsRepositoryPort = scheduledJobsRepositoryPort;
        this.deletedScheduledJobsRepositoryPort = deletedScheduledJobsRepositoryPort;
    }

    @Override
    public void schedule(JobDTO jobDTO) {
        String jobId = jobDTO.getJobName();
        String url = jobDTO.getUrl();

        jobScheduler.<HttpJobService>scheduleRecurrently(
                jobId,
                jobDTO.getCronExpression(),
                x -> x.makeHttpCall(url, jobId)
        );

    }

    @Override
    public void deleteSchedule(String jobName) {
        jobScheduler.delete(jobName);
    }

    @Override
    public void updateJob(JobDTO jobDTO){
        String jobId = jobDTO.getJobName();
        String url = jobDTO.getUrl();

        jobScheduler.<HttpJobService>scheduleRecurrently(
                jobId,
                jobDTO.getCronExpression(),
                x -> x.makeHttpCall(url, jobId)
        );
    }

    @Override
    public void triggerJob(String jobId) {
        log.info("start get reccrutingjob");
        RecurringJob recurringJob = storageProvider.getRecurringJobs().stream()
                .filter(job -> jobId.equals(job.getId()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        String.format("Recurring job with ID '%s' not found. Available jobs: %s",
                                jobId,
                                storageProvider.getRecurringJobs().stream()
                                        .map(RecurringJob::getId)
                                        .collect(Collectors.toList()))
                ));
        log.info("end get reccrutingjob");
        try {
            String url = (String) recurringJob.getJobDetails().getJobParameters().get(0).getObject();
            log.info("start schedule ");
            // Create a new job with metadata using JobBuilder
            jobScheduler.<HttpJobService>enqueue(x -> x.makeHttpCall(url, jobId));
            log.info("end schedule ");
        } catch (Exception e) {
            throw new RuntimeException("Failed to trigger job: " + jobId, e);
        }
    }

    @Override
    public List<JobHistory> getAllJobHistory() {
        try {
            Set<Job> uniqueJobs = new LinkedHashSet<>(); // Avoid duplicates

            StateName[] states = {
                    StateName.SUCCEEDED,
                    StateName.FAILED
            };

            // Fetch jobs for each state and add to a Set to avoid duplicates
            for (StateName state : states) {
                List<Job> stateJobs = storageProvider.getJobs(
                        state,
                        PageRequest.descOnUpdatedAt(100) // Latest jobs first
                );
                uniqueJobs.addAll(stateJobs);
            }

            // Convert to JobHistory, sort by updatedAt (descending)
            return uniqueJobs.stream()
                    .sorted(Comparator.comparing(Job::getUpdatedAt).reversed())
                    .map(this::mapToJobHistory)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving job history", e);
        }
    }

    public List<JobHistory> getLastJobsHistory() {
        List<JobHistory> allHistory = getAllJobHistory();
        allHistory.sort((a, b) -> b.getRunnedAt().compareTo(a.getRunnedAt()));
        return allHistory.stream().limit(10).collect(Collectors.toList());
    }

    private JobHistory mapToJobHistory(Job job) {
        String exceptionMessage = null;
        String stackTrace = null;
        String triggerType;
        String recurringJobId;

        if (job.getRecurringJobId().isEmpty()) {
            triggerType = "MANUAL";
            // Try to get jobId from job parameters
            List<JobParameter> params = job.getJobDetails().getJobParameters();
            String paramJobId = null;
            if (params.size() > 1 && params.get(1).getObject() instanceof String) {
                paramJobId = (String) params.get(1).getObject();
            }
            recurringJobId = paramJobId;
        } else {
            triggerType = "AUTOMATIC";
            recurringJobId = job.getRecurringJobId().orElse(null);
        }

        if (job.getState() == StateName.FAILED) {
            try {
                // Get the job's metadata
                Map<String, Object> metadata = job.getMetadata();

                // Check if metadata contains jobHistory or exception details
                if (metadata != null && !metadata.isEmpty()) {
                    // Option 1: Look for exception details in metadata directly
                    if (metadata.containsKey("exceptionMessage")) {
                        exceptionMessage = (String) metadata.get("exceptionMessage");
                    }
                    if (metadata.containsKey("stackTrace")) {
                        stackTrace = (String) metadata.get("stackTrace");
                    }

                    // Option 2: Look for jobHistory in metadata
                    if (exceptionMessage == null && metadata.containsKey("jobHistory")) {
                        Object jobHistory = metadata.get("jobHistory");
                        if (jobHistory instanceof List) {
                            List<?> historyList = (List<?>) jobHistory;
                            // Find the most recent failed state
                            for (int i = historyList.size() - 1; i >= 0; i--) {
                                Object state = historyList.get(i);
                                if (state instanceof Map) {
                                    Map<?, ?> stateMap = (Map<?, ?>) state;
                                    if ("FAILED".equals(stateMap.get("state"))) {
                                        exceptionMessage = (String) stateMap.get("exceptionMessage");
                                        stackTrace = (String) stateMap.get("stackTrace");
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.err.println("Error accessing job metadata: " + e.getMessage());
            }

            // If still not found, try to get it using reflection
            if (exceptionMessage == null) {
                try {
                    // Try to get the jobHistory field using reflection
                    Field jobHistoryField = job.getClass().getDeclaredField("jobHistory");
                    jobHistoryField.setAccessible(true);
                    List<?> jobHistory = (List<?>) jobHistoryField.get(job);

                    // Find the most recent FailedState
                    for (int i = jobHistory.size() - 1; i >= 0; i--) {
                        Object state = jobHistory.get(i);
                        if (state instanceof org.jobrunr.jobs.states.FailedState) {
                            org.jobrunr.jobs.states.FailedState failedState =
                                    (org.jobrunr.jobs.states.FailedState) state;
                            exceptionMessage = failedState.getExceptionMessage();
                            stackTrace = failedState.getStackTrace();
                            break;
                        }
                    }
                } catch (Exception e) {
                    System.err.println("Error accessing job history via reflection: " + e.getMessage());
                }
            }
        }

        return new JobHistory(
                job.getId().toString(),
                recurringJobId,
                job.getCreatedAt().atZone(ZoneId.systemDefault()),
                job.getState().name(),
                exceptionMessage,
                stackTrace,
                triggerType
        );
    }

    @Override
    public List<JobHistory> getJobHistoryByName(String name) {
        return getAllJobHistory().stream()
                .filter(jobHistory -> jobHistory.getJobName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    @Override
    public List<JobHistory> getJobHistoryByState(String state) {
        return getAllJobHistory().stream()
                .filter(jobHistory -> jobHistory.getState().equalsIgnoreCase(state))
                .collect(Collectors.toList());
    }


    @Override
    public List<JobDisplay> getAllJobDisplays() {
        List<JobDTO> jobs = scheduledJobsRepositoryPort.findAll();

        return jobs.stream().map(job -> {
            RecurringJob recurringJob = storageProvider.getRecurringJobs().stream()
                    .filter(rj -> rj.getId().equals(job.getJobName()))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Job not found: " + job.getJobName()));

            JobDetails jobDetails = recurringJob.getJobDetails();

            // Extract ZoneId from job parameters
            String zoneId = jobDetails.getJobParameters().stream()
                    .filter(param -> param.getObject() instanceof String && param.getObject().toString().startsWith("ZoneId:"))
                    .map(param -> param.getObject().toString().replace("ZoneId:", ""))
                    .findFirst()
                    .orElse(ZoneId.systemDefault().toString());

            // Convert nextRun from Instant to ZonedDateTime
            ZonedDateTime nextRun = recurringJob.getNextRun().atZone(ZoneId.of(zoneId));

            return new JobDisplay(job, zoneId, nextRun);
        }).collect(Collectors.toList());
    }

    @Transactional
    @Override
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

        // Schedule the job
        JobDTO jobDTO = new JobDTO(deletedJob.getJobName(), deletedJob.getCronExpression(), deletedJob.getUrl());
        this.schedule(jobDTO);
        // Save the job to JobMetadata
        scheduledJobsRepositoryPort.create(deletedJob);
        // Delete the job from DeletedJob table
        deletedScheduledJobsRepositoryPort.deleteDeletedJob(jobName);

    }


}