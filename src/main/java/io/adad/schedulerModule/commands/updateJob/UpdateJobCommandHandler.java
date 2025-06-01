package io.adad.schedulerModule.commands.updateJob;


import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class UpdateJobCommandHandler {
    private final JobPersistencePort jobPersistencePort;
    private final JobSchedulerPort jobSchedulerPort;


    public UpdateJobCommandHandler(JobPersistencePort jobPersistencePort,JobSchedulerPort jobSchedulerPort) {
        this.jobPersistencePort = jobPersistencePort;
        this.jobSchedulerPort=jobSchedulerPort;
    }

    @Transactional
    public void handle(UpdateJobCommand command) {

        JobDTO jobDTO = jobPersistencePort.findByName(command.getJobName())
                .orElseThrow(() -> new RuntimeException("job with name " + command.getJobName() + " not found" ));
        jobDTO.setCronExpression(command.getCron());
        jobDTO.setUrl(command.getUrl());
        jobPersistencePort.updateJob(jobDTO);
        jobSchedulerPort.updateJob(jobDTO);

    }
}