package io.adad.schedulerModule.queries.getAllJobsHistory;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.JobSchedulerHistoryPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetAllJobsHistoryQueryHandler {

    private final JobSchedulerHistoryPort jobSchedulerHistoryPort;

    public GetAllJobsHistoryQueryHandler ( JobSchedulerHistoryPort jobSchedulerHistoryPort){
        this.jobSchedulerHistoryPort=jobSchedulerHistoryPort;
    }

    public List<JobHistory> handle(GetAllJobsHistoryQuery query){
        return this.jobSchedulerHistoryPort.getAllJobHistory();
    }

}
