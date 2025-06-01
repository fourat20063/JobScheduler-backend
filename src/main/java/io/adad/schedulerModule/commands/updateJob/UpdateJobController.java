package io.adad.schedulerModule.commands.updateJob;
import io.adad.schedulerModule.domain.JobDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jobs")
public class UpdateJobController {
    private final UpdateJobCommandHandler commandHandler;

    public UpdateJobController(UpdateJobCommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateJob(@RequestBody JobDTO jobDTO) {
        try {
            commandHandler.handle(new UpdateJobCommand(jobDTO.getJobName(), jobDTO.getUrl(), jobDTO.getCronExpression()));
            return ResponseEntity.ok(jobDTO);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to update job: " + e.getMessage());
        }
    }
    }

