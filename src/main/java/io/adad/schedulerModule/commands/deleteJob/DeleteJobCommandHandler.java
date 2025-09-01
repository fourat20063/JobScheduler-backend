package io.adad.schedulerModule.commands.deleteJob;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.DeletedScheduledJobsRepositoryPort;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DeleteJobCommandHandler {


    private final ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;
    private final DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort;
    private final JobSchedulerPort jobSchedulerPort;


    public DeleteJobCommandHandler(JobSchedulerPort jobSchedulerPort, ScheduledJobsRepositoryPort scheduledJobsRepositoryPort,DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort) {
        this.jobSchedulerPort = jobSchedulerPort;
        this.scheduledJobsRepositoryPort = scheduledJobsRepositoryPort;
        this.deletedScheduledJobsRepositoryPort = deletedScheduledJobsRepositoryPort;
    }
    @Transactional
    public void handle(DeleteJobCommand command) {
        JobDTO jobDTO = scheduledJobsRepositoryPort.findByName(command.getJobName())
                .orElseThrow(() -> new RuntimeException("job with name " + command.getJobName() + " not found" ));
        deletedScheduledJobsRepositoryPort.create(jobDTO);
        scheduledJobsRepositoryPort.delete(jobDTO.getJobName());
        jobSchedulerPort.deleteSchedule(jobDTO.getJobName());
    }
}