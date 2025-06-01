package io.adad.schedulerModule.commands.deleteJob;

import io.adad.schedulerModule.constants.JobConstants;
import io.adad.schedulerModule.domain.ResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeleteJobControllerTest {
    @Mock
    private DeleteJobCommandHandler commandHandler;
    @InjectMocks
    private DeleteJobController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testDeleteJob_Success() {
        ResponseEntity<ResponseDTO> response = controller.deleteJob("job1");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(JobConstants.delete_message, response.getBody());
    }

    @Test
    void testDeleteJob_Exception() {
        doThrow(new RuntimeException("error")).when(commandHandler).handle(any(DeleteJobCommand.class));
        ResponseEntity<ResponseDTO> response = controller.deleteJob("job1");
        assertEquals(500, response.getStatusCodeValue());
        assertEquals(JobConstants.delete_message, response.getBody());
    }
} 