package io.adad.schedulerModule.queries.getDeletedJob;

import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.queries.getJob.GetJobQuery;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/deletedJobs")
public class GetDeletedJobController {
    private final GetDeletedJobQueryHandler queryHandler;

    public GetDeletedJobController(GetDeletedJobQueryHandler queryHandler) {
        this.queryHandler = queryHandler;
    }

    @GetMapping("/{jobName}")
    public ResponseEntity<DeletedJobDTO> getDeletedJob(@PathVariable String jobName) {
        try {
            Optional<DeletedJobDTO> deletedJobDTO = queryHandler.handle(new GetDeletedJobQuery(jobName));
            return deletedJobDTO.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
