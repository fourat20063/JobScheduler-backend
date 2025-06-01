package io.adad.schedulerModule.queries.getJobsHistoryByName;


import io.adad.schedulerModule.domain.JobHistory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/jobsHistory")
public class GetJobsHistoryByNameController {

    private final GetJobsHistoryByNameQueryHandler getJobsHistoryByNameQueryHandler;

    public GetJobsHistoryByNameController(GetJobsHistoryByNameQueryHandler getJobsHistoryByNameQueryHandler) {
        this.getJobsHistoryByNameQueryHandler = getJobsHistoryByNameQueryHandler;
    }

     @GetMapping("/get/{name}")
     public List<JobHistory> getJobsHistoryByName(@PathVariable String name) {
        return getJobsHistoryByNameQueryHandler.handle(new GetJobsHistoryByNameQuery(name));
     }

}
