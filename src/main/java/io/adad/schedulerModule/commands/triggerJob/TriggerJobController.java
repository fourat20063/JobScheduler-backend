package io.adad.schedulerModule.commands.triggerJob;


import io.adad.schedulerModule.constants.JobConstants;
import io.adad.schedulerModule.domain.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/jobs")
public class TriggerJobController {

    private final TriggerJobCommandHandler commandHandler;

    public TriggerJobController(TriggerJobCommandHandler commandHandler){
        this.commandHandler=commandHandler;
    }

    @PostMapping("/trigger")
    public ResponseEntity<ResponseDTO> triggerJob(@RequestParam String jobName) {
        try {
            commandHandler.handle(new TriggerJobCommand(jobName));
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseDTO(JobConstants.message_200,JobConstants.delete_message));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseDTO(JobConstants.message_200,JobConstants.delete_message));

        }
    }

}
