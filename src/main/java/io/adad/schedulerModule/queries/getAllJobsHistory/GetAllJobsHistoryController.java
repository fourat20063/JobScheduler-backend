package io.adad.schedulerModule.queries.getAllJobsHistory;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.domain.JobHistory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/jobsHistory")
public class GetAllJobsHistoryController {
    private final GetAllJobsHistoryQueryHandler getAllJobsHistoryQueryHandler;

    public GetAllJobsHistoryController(GetAllJobsHistoryQueryHandler getAllJobsHistoryQueryHandler){
        this.getAllJobsHistoryQueryHandler=getAllJobsHistoryQueryHandler;
    }

    @GetMapping
    public List<JobHistory> getAllJobsHistory(){
        return getAllJobsHistoryQueryHandler.handle(new GetAllJobsHistoryQuery());
    }
}
