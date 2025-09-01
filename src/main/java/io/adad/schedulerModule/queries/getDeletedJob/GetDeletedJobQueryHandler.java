package io.adad.schedulerModule.queries.getDeletedJob;


import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.ports.DeletedScheduledJobsRepositoryPort;
import io.adad.schedulerModule.ports.JobPersistencePort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GetDeletedJobQueryHandler {

    private final DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort;

    public GetDeletedJobQueryHandler(DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort) {

        this.deletedScheduledJobsRepositoryPort = deletedScheduledJobsRepositoryPort;
    }

    public Optional<DeletedJobDTO> handle(GetDeletedJobQuery query) {
        try {
            return deletedScheduledJobsRepositoryPort.findDeletedJobByName(query.getJobName());
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }
}
