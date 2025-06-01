package io.adad.schedulerModule.queries.getJobsHistoryByState;

import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.JobSchedulerHistoryPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetJobsHistoryByStateQueryHandler {

    private final JobSchedulerHistoryPort jobSchedulerHistoryPort;

    public GetJobsHistoryByStateQueryHandler(JobSchedulerHistoryPort jobSchedulerHistoryPort){
        this.jobSchedulerHistoryPort=jobSchedulerHistoryPort;
    }

    public List<JobHistory> handle(GetJobsHistoryByStateQuery query){return this.jobSchedulerHistoryPort.getJobHistoryByState(query.getState());}
}
