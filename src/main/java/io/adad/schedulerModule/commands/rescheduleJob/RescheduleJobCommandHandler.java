package io.adad.schedulerModule.commands.rescheduleJob;


import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class RescheduleJobCommandHandler {

    private final JobSchedulerPort jobSchedulerPort;
    private final JobPersistencePort jobPersistencePort;

    public RescheduleJobCommandHandler(JobSchedulerPort jobSchedulerPort, JobPersistencePort jobPersistencePort) {
        this.jobSchedulerPort = jobSchedulerPort;
        this.jobPersistencePort = jobPersistencePort;
    }


    public void handle(RescheduleJobCommand command) {
        // Check if the job exists
        if (jobPersistencePort.findByName(command.getJobName()).isPresent()) {
            throw new IllegalArgumentException("Job with name '" + command.getJobName() + "' already exists.");
        }
        // Reschedule the job
        jobSchedulerPort.reschedule(command.getJobName());


    }

}

