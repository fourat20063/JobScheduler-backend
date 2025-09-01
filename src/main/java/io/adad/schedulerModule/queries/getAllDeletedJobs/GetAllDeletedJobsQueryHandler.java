package io.adad.schedulerModule.queries.getAllDeletedJobs;


import io.adad.schedulerModule.database.deletedJobEntity.DeletedScheduledJobsRepository;
import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.ports.DeletedScheduledJobsRepositoryPort;
import io.adad.schedulerModule.ports.JobPersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllDeletedJobsQueryHandler {

    private final DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepository;

    public GetAllDeletedJobsQueryHandler(DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepository) {
        this.deletedScheduledJobsRepository = deletedScheduledJobsRepository;
    }
    public List<DeletedJobDTO> handle(GetAllDeletedJobsQuery query) {
        return deletedScheduledJobsRepository.findAll();
    }


}
