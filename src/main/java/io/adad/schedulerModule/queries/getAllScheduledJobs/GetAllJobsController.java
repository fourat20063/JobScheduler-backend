package io.adad.schedulerModule.queries.getAllScheduledJobs;


import io.adad.schedulerModule.domain.JobDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/alljobs")
public class GetAllJobsController {

    private final GetAllJobsQueryHandler getAllJobsQueryHandler;

    public GetAllJobsController(GetAllJobsQueryHandler getAllJobsQueryHandler){
        this.getAllJobsQueryHandler=getAllJobsQueryHandler;
    }

    @GetMapping
    public List<JobDTO> getAllJobs(){
        return getAllJobsQueryHandler.handle(new GetAllJobsQuery());
    }
}
