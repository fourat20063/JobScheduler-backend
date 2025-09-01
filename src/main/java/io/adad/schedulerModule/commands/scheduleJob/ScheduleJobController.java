package io.adad.schedulerModule.commands.scheduleJob;

import io.adad.schedulerModule.domain.JobDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/jobs")
//@HttpResponseStatus(HttpStatus.CREATED) // ✅ pour indiquer que la ressource a été créée
public class ScheduleJobController {
    private final ScheduleJobCommandHandler commandHandler;

    public ScheduleJobController(ScheduleJobCommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    @PostMapping("/schedule")
    public ResponseEntity<?> scheduleJob(@RequestBody JobDTO jobDTO) {
        try {
            this.commandHandler.handle(new ScheduleJobCommand(jobDTO.getJobName(), jobDTO.getCronExpression(), jobDTO.getUrl()));
            return ResponseEntity.ok(jobDTO); // ✅ succès -> renvoyer Job
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to schedule job: " + e.getMessage()); // ✅ erreur -> ResponseEntity aussi
        }
    }
}