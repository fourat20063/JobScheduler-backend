package io.adad.schedulerModule.queries.getAllScheduledJobs;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllJobsQueryHandler {

    private final ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;
    public GetAllJobsQueryHandler(ScheduledJobsRepositoryPort scheduledJobsRepository) {
        this.scheduledJobsRepositoryPort = scheduledJobsRepository;
    }

    public List<JobDTO> handle(GetAllJobsQuery query){

        return this.scheduledJobsRepositoryPort.findAll();
    }


}
