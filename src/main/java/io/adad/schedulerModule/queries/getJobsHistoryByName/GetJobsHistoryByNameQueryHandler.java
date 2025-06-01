package io.adad.schedulerModule.queries.getJobsHistoryByName;

import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.JobSchedulerHistoryPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetJobsHistoryByNameQueryHandler {

    private final JobSchedulerHistoryPort jobSchedulerHistoryPort;

    public GetJobsHistoryByNameQueryHandler(JobSchedulerHistoryPort jobSchedulerHistoryPort) {
        this.jobSchedulerHistoryPort = jobSchedulerHistoryPort;
    }

    public List<JobHistory> handle(GetJobsHistoryByNameQuery query) {
        return this.jobSchedulerHistoryPort.getJobHistoryByName(query.getName());
    }

}
