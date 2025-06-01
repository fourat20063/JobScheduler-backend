package io.adad.schedulerModule.commands.deleteJob;

import io.adad.schedulerModule.constants.JobConstants;
import io.adad.schedulerModule.domain.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jobs")
public class DeleteJobController {
    private final DeleteJobCommandHandler commandHandler;

    public DeleteJobController(DeleteJobCommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDTO> deleteJob(@RequestParam String jobName) {
        try {
            commandHandler.handle(new DeleteJobCommand(jobName));
            return ResponseEntity.status(HttpStatus.OK).body(new ResponseDTO(JobConstants.message_200,JobConstants.delete_message));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseDTO(JobConstants.message_200,JobConstants.delete_message));

        }
    }
}