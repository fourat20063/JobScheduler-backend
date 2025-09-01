package io.adad.schedulerModule.commands.rescheduleJob;


import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class RescheduleJobCommandHandler {

    private final JobSchedulerPort jobSchedulerPort;
    private final ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;

    public RescheduleJobCommandHandler(JobSchedulerPort jobSchedulerPort, ScheduledJobsRepositoryPort scheduledJobsRepositoryPort) {
        this.jobSchedulerPort = jobSchedulerPort;
        this.scheduledJobsRepositoryPort = scheduledJobsRepositoryPort;
    }


    public void handle(RescheduleJobCommand command) {
        // Check if the job exists
        if (scheduledJobsRepositoryPort.findByName(command.getJobName()).isPresent()) {
            throw new IllegalArgumentException("Job with name '" + command.getJobName() + "' already exists.");
        }
        // Reschedule the job
        jobSchedulerPort.reschedule(command.getJobName());


    }

}

