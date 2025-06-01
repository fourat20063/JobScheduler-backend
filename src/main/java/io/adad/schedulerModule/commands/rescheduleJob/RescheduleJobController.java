package io.adad.schedulerModule.commands.rescheduleJob;

import io.adad.schedulerModule.constants.JobConstants;
import io.adad.schedulerModule.domain.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/deletedJobs")
public class RescheduleJobController {
    private final RescheduleJobCommandHandler commandHandler;

    public RescheduleJobController(RescheduleJobCommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    @PostMapping("/reschedule")
    public ResponseEntity<ResponseDTO> rescheduleJob(@RequestParam String jobName) {
        try {
            commandHandler.handle(new RescheduleJobCommand(jobName));
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseDTO(JobConstants.message_200, JobConstants.reschedule_message));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseDTO(JobConstants.message_500, JobConstants.reschedule_message));
        }
    }


}
