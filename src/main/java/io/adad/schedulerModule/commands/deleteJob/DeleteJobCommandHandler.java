package io.adad.schedulerModule.commands.deleteJob;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DeleteJobCommandHandler {
    private final JobPersistencePort jobPersistencePort;
    private final JobSchedulerPort jobSchedulerPort;

    public DeleteJobCommandHandler(JobPersistencePort jobPersistencePort, JobSchedulerPort jobSchedulerPort) {
        this.jobPersistencePort = jobPersistencePort;
        this.jobSchedulerPort = jobSchedulerPort;
    }
    @Transactional
    public void handle(DeleteJobCommand command) {
        JobDTO jobDTO = jobPersistencePort.findByName(command.getJobName())
                .orElseThrow(() -> new RuntimeException("job with name " + command.getJobName() + " not found" ));
        jobPersistencePort.saveDeletedJob(jobDTO);
        jobPersistencePort.delete(jobDTO.getJobName());
        jobSchedulerPort.deleteSchedule(jobDTO.getJobName());
    }
}