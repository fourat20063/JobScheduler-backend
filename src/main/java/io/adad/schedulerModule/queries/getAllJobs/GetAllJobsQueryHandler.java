package io.adad.schedulerModule.queries.getAllJobs;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllJobsQueryHandler {

    private final JobPersistencePort jobPersistencePort;

    public GetAllJobsQueryHandler ( JobPersistencePort jobPersistencePort){
        this.jobPersistencePort=jobPersistencePort;
    }

    public List<JobDTO> handle(GetAllJobsQuery query){
        return this.jobPersistencePort.findAll();
    }
}
