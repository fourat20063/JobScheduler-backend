package io.adad.schedulerModule.queries.getCountStateJobsDashboard;

import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.JobSchedulerHistoryPort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetCountStateJobsDashboardQueryHandler {

    private final JobSchedulerHistoryPort jobSchedulerHistoryPort;

    public GetCountStateJobsDashboardQueryHandler(JobSchedulerHistoryPort jobSchedulerHistoryPort) {
        this.jobSchedulerHistoryPort = jobSchedulerHistoryPort;
    }

    public int handle(GetCountStateJobsDashboardQuery query) {
        List<JobHistory> jobs = jobSchedulerHistoryPort.getJobHistoryByState(query.getState());
        return jobs.size();
    }

}
