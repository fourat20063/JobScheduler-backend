package io.adad.schedulerModule.commands.triggerJob;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import org.springframework.stereotype.Component;

@Component
public class TriggerJobCommandHandler {

    private final JobSchedulerPort jobSchedulerPort;
    private final JobPersistencePort jobPersistencePort;

    public TriggerJobCommandHandler(JobPersistencePort jobPersistencePort,JobSchedulerPort jobSchedulerPort){
        this.jobPersistencePort=jobPersistencePort;
        this.jobSchedulerPort=jobSchedulerPort;
    }

    public void handle(TriggerJobCommand command){
        JobDTO jobDTO = jobPersistencePort.findByName(command.getJobName())
                .orElseThrow(() -> new RuntimeException("job with name " + command.getJobName() + " not found" ));
        jobSchedulerPort.triggerJob(jobDTO.getJobName());

    }
}
