package io.adad.schedulerModule.queries.getCountJobsDashboard;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/countJobs")
public class GetTotalJobCountController {

    private final GetTotalJobCountQueryHandler getTotalJobCountQueryHandler;

    public GetTotalJobCountController(GetTotalJobCountQueryHandler getTotalJobCountQueryHandler) {
        this.getTotalJobCountQueryHandler = getTotalJobCountQueryHandler;
    }
    @RequestMapping
    public long getTotalJobCount() {
        return getTotalJobCountQueryHandler.handle(new GetTotalJobCountQuery());
    }


}
