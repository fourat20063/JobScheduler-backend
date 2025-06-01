package io.adad.schedulerModule.queries.getJobsHistoryByState;

import io.adad.schedulerModule.domain.JobHistory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/jobsHistory")
public class GetJobsHistoryByStateController {

    private GetJobsHistoryByStateQueryHandler getJobsHistoryByStateQueryHandler;

    public GetJobsHistoryByStateController(GetJobsHistoryByStateQueryHandler getJobsHistoryByStateQueryHandler){
        this.getJobsHistoryByStateQueryHandler = getJobsHistoryByStateQueryHandler;
    }

    @GetMapping("/{state}")
    public List<JobHistory> getJobsHistoryByState(@PathVariable String state){
        return getJobsHistoryByStateQueryHandler.handle(new GetJobsHistoryByStateQuery(state));
    }
}
