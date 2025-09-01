package io.adad.schedulerModule.queries.getCountJobsDashboard;

import io.adad.schedulerModule.ports.JobPersistencePort;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class GetTotalJobCountQueryHandler {
    private final ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;

    public GetTotalJobCountQueryHandler(ScheduledJobsRepositoryPort scheduledJobsRepositoryPort) {
        this.scheduledJobsRepositoryPort = scheduledJobsRepositoryPort;
    }

    public long handle(GetTotalJobCountQuery query) {
        return scheduledJobsRepositoryPort.getTotalJobCount();
    }
}
