package io.adad.schedulerModule.queries.getLastJobsHistoryDashboard;

import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.JobSchedulerHistoryPort;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class getLastJobsHistoryDashboardQueryHandler {
    private final JobSchedulerHistoryPort jobSchedulerHistoryPort;

    public getLastJobsHistoryDashboardQueryHandler(JobSchedulerHistoryPort jobSchedulerHistoryPort) {
        this.jobSchedulerHistoryPort = jobSchedulerHistoryPort;
    }

    public List<JobHistory> handle(getLastJobsHistoryDashboardQuery query) {
        return jobSchedulerHistoryPort.getLastJobsHistory();
    }
}
