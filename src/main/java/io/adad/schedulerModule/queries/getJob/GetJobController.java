package io.adad.schedulerModule.queries.getJob;

import io.adad.schedulerModule.domain.JobDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/jobs")
public class GetJobController {
    private final GetJobQueryHandler queryHandler;

    public GetJobController(GetJobQueryHandler queryHandler) {
        this.queryHandler = queryHandler;
    }

    @GetMapping("/get/{jobName}")  // Changed back to include "/get/" in the path
    public ResponseEntity<JobDTO> getJob(@PathVariable String jobName) {
        try {
            Optional<JobDTO> job = queryHandler.handle(new GetJobQuery(jobName));
            return job.map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
