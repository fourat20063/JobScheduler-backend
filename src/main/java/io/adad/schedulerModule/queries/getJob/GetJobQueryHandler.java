package io.adad.schedulerModule.queries.getJob;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class GetJobQueryHandler {

    private final ScheduledJobsRepositoryPort scheduledJobsRepository;

    public GetJobQueryHandler(ScheduledJobsRepositoryPort scheduledJobsRepository){
        this.scheduledJobsRepository = scheduledJobsRepository;
    }

    public Optional<JobDTO> handle(GetJobQuery query){
        try {
            return scheduledJobsRepository.findByName(query.getJobName());
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }


}
