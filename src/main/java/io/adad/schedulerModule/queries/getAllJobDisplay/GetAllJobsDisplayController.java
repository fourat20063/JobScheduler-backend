package io.adad.schedulerModule.queries.getAllJobDisplay;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.domain.JobDisplay;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/jobs")
public class GetAllJobsDisplayController {

    private final GetAllJobsDisplayQueryHandler getAllJobsDisplayQueryHandler;

    public GetAllJobsDisplayController(GetAllJobsDisplayQueryHandler getAllJobsDisplayQueryHandler){
        this.getAllJobsDisplayQueryHandler=getAllJobsDisplayQueryHandler;
    }

    @GetMapping
    public List<JobDisplay> getAllJobs(){
        return getAllJobsDisplayQueryHandler.handle(new GetAllJobsDisplayQuery());
    }
}
