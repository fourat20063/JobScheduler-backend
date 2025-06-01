package io.adad.schedulerModule.queries.getAllDeletedJobs;


import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllDeletedJobsQueryHandler {

    private final JobPersistencePort jobPersistencePort;

    public GetAllDeletedJobsQueryHandler(JobPersistencePort jobPersistencePort) {
        this.jobPersistencePort = jobPersistencePort;
    }
    public List<DeletedJobDTO> handle(GetAllDeletedJobsQuery query) {
        return jobPersistencePort.getAllDeletedJobs();
    }


}
