package io.adad.schedulerModule.queries.getCountJobsDashboard;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/countJobs")
public class getTotalJobCountController {

    private final getTotalJobCountQueryHandler getTotalJobCountQueryHandler;

    public getTotalJobCountController(getTotalJobCountQueryHandler getTotalJobCountQueryHandler) {
        this.getTotalJobCountQueryHandler = getTotalJobCountQueryHandler;
    }
    @RequestMapping
    public long getTotalJobCount() {
        return getTotalJobCountQueryHandler.handle(new getTotalJobCountQuery());
    }


}
