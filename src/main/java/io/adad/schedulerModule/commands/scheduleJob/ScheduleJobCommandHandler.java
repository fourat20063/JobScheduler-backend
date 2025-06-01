package io.adad.schedulerModule.commands.scheduleJob;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class ScheduleJobCommandHandler {

    private final JobPersistencePort jobPersistencePort;
    private final JobSchedulerPort jobSchedulerPort;

   public ScheduleJobCommandHandler(JobPersistencePort jobPersistencePort, JobSchedulerPort jobSchedulerPort) {
       this.jobPersistencePort = jobPersistencePort;
       this.jobSchedulerPort = jobSchedulerPort;
   }

    @Transactional
    public void handle(ScheduleJobCommand command) {
        // Check if the job already exists
        if (jobPersistencePort.findByName(command.getJobName()).isPresent()) {
            throw new IllegalArgumentException("Job with name '" + command.getJobName() + "' already exists.");
        }

        // Proceed with saving and scheduling the job
        JobDTO jobDTO = new JobDTO(command.getJobName(), command.getCronExpression(), command.getUrl());
        jobPersistencePort.save(jobDTO);
        jobSchedulerPort.schedule(jobDTO);
    }
}