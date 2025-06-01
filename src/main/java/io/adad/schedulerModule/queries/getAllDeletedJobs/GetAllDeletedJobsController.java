package io.adad.schedulerModule.queries.getAllDeletedJobs;


import io.adad.schedulerModule.domain.DeletedJobDTO;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/deletedJobs")
public class GetAllDeletedJobsController {

    private final GetAllDeletedJobsQueryHandler getAllDeletedJobsQueryHandler;

    public GetAllDeletedJobsController(GetAllDeletedJobsQueryHandler getAllDeletedJobsQueryHandler){
        this.getAllDeletedJobsQueryHandler=getAllDeletedJobsQueryHandler;
    }

    @RequestMapping
    public List<DeletedJobDTO> getAllDeletedJobs(){
        return getAllDeletedJobsQueryHandler.handle(new GetAllDeletedJobsQuery());
    }
}
