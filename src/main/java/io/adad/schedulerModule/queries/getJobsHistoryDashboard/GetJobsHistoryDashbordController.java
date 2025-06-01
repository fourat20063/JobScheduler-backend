package io.adad.schedulerModule.queries.getJobsHistoryDashboard;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jobsHistoryDashboard")
public class GetJobsHistoryDashbordController {
    private final GetJobsHistoryDashbordQueryHandler getJobsHistoryDashbordQueryHandler;

    public GetJobsHistoryDashbordController(GetJobsHistoryDashbordQueryHandler getJobsHistoryDashbordQueryHandler) {
        this.getJobsHistoryDashbordQueryHandler = getJobsHistoryDashbordQueryHandler;
    }

    @RequestMapping
    public Object getJobsHistoryDashboard() {
        return getJobsHistoryDashbordQueryHandler.handle(new GetJobsHistoryDashbordQuery());
    }
}
