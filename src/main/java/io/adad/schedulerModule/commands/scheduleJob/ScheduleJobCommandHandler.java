package io.adad.schedulerModule.commands.scheduleJob;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ScheduleJobCommandHandler {

    private final ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;
    private final JobSchedulerPort jobSchedulerPort;

   public ScheduleJobCommandHandler(ScheduledJobsRepositoryPort scheduledJobsRepositoryPort,JobSchedulerPort jobSchedulerPort) {
       this.scheduledJobsRepositoryPort = scheduledJobsRepositoryPort;
       this.jobSchedulerPort = jobSchedulerPort;
   }

    @Transactional
    public void handle(ScheduleJobCommand command) {
        // Check if the job already exists
        if (scheduledJobsRepositoryPort.findByName(command.getJobName()).isPresent()) {
            throw new IllegalArgumentException("Job with name '" + command.getJobName() + "' already exists.");
        }
        // Proceed with saving and scheduling the job
        JobDTO jobDTO = new JobDTO(command.getJobName(), command.getCronExpression(), command.getUrl());
        scheduledJobsRepositoryPort.create(jobDTO);
        jobSchedulerPort.schedule(jobDTO);

    }
}