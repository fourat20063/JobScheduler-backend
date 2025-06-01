package io.adad.schedulerModule.queries.getLastJobsHistoryDashboard;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lastJobsHistoryDashboard")
public class getLastJobsHistoryDashboardController {
    private final getLastJobsHistoryDashboardQueryHandler getLastJobsHistoryDashboardQueryHandler;

    public getLastJobsHistoryDashboardController(getLastJobsHistoryDashboardQueryHandler getLastJobsHistoryDashboardQueryHandler) {
        this.getLastJobsHistoryDashboardQueryHandler = getLastJobsHistoryDashboardQueryHandler;
    }

    @RequestMapping
    public Object getLastJobsHistoryDashboard() {
        return getLastJobsHistoryDashboardQueryHandler.handle(new getLastJobsHistoryDashboardQuery());
    }
}
