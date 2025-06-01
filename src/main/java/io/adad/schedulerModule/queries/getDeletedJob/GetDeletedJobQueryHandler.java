package io.adad.schedulerModule.queries.getDeletedJob;


import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GetDeletedJobQueryHandler {

    private final JobPersistencePort jobPersistencePort;

    public GetDeletedJobQueryHandler(JobPersistencePort jobPersistencePort) {

        this.jobPersistencePort = jobPersistencePort;
    }

    public Optional<DeletedJobDTO> handle(GetDeletedJobQuery query) {
        try {
            return jobPersistencePort.findDeletedJobByName(query.getJobName());
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
}
