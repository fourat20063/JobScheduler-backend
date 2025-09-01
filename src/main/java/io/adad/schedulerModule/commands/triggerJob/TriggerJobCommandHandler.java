package io.adad.schedulerModule.commands.triggerJob;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class TriggerJobCommandHandler {

    private final JobSchedulerPort jobSchedulerPort;
    private final ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;

    public TriggerJobCommandHandler(ScheduledJobsRepositoryPort scheduledJobsRepositoryPort,JobSchedulerPort jobSchedulerPort){
        this.scheduledJobsRepositoryPort=scheduledJobsRepositoryPort;
        this.jobSchedulerPort=jobSchedulerPort;
    }

    public void handle(TriggerJobCommand command){
        JobDTO jobDTO = scheduledJobsRepositoryPort.findByName(command.getJobName())
                .orElseThrow(() -> new RuntimeException("job with name " + command.getJobName() + " not found" ));
        jobSchedulerPort.triggerJob(jobDTO.getJobName());

    }
}
