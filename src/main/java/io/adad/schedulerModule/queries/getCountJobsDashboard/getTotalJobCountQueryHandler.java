package io.adad.schedulerModule.queries.getCountJobsDashboard;

import io.adad.schedulerModule.ports.JobPersistencePort;
import org.springframework.stereotype.Component;

@Component
public class getTotalJobCountQueryHandler {
    private final JobPersistencePort jobPersistencePort;

    public getTotalJobCountQueryHandler(JobPersistencePort jobPersistencePort) {
        this.jobPersistencePort = jobPersistencePort;
    }

    public long handle(getTotalJobCountQuery query) {
        return jobPersistencePort.getTotalJobCount();
    }
}
