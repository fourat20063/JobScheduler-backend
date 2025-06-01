package io.adad.schedulerModule.queries.getJob;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class GetJobQueryHandler {

    private final JobPersistencePort jobPersistencePort;

    public GetJobQueryHandler(JobPersistencePort jobPersistencePort){
        this.jobPersistencePort = jobPersistencePort;
    }

    public Optional<JobDTO> handle(GetJobQuery query){
        try {
            return jobPersistencePort.findByName(query.getJobName());
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }


}
