package io.adad.schedulerModule.queries.getCountStateJobsDashboard;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/countStateJobsDashboard")
public class GetCountStateJobsDashboardController {
    private final GetCountStateJobsDashboardQueryHandler getCountStateJobsDashboardQueryHandler;

    public GetCountStateJobsDashboardController(GetCountStateJobsDashboardQueryHandler getCountStateJobsDashboardQueryHandler) {
        this.getCountStateJobsDashboardQueryHandler = getCountStateJobsDashboardQueryHandler;
    }

    @GetMapping("/{state}")
    public int getJobsHistoryByState(@PathVariable String state){
        return getCountStateJobsDashboardQueryHandler.handle(new GetCountStateJobsDashboardQuery(state));
    }
}
