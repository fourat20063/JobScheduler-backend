package io.adad.schedulerModule.commands.triggerJob;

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

class TriggerJobControllerTest {
    @Mock
    private TriggerJobCommandHandler commandHandler;
    @InjectMocks
    private TriggerJobController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testTriggerJob_Success() {
        ResponseEntity<ResponseDTO> response = controller.triggerJob("job1");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(JobConstants.delete_message, response.getBody());
    }

    @Test
    void testTriggerJob_Exception() {
        doThrow(new RuntimeException("error")).when(commandHandler).handle(any(TriggerJobCommand.class));
        ResponseEntity<ResponseDTO> response = controller.triggerJob("job1");
        assertEquals(500, response.getStatusCodeValue());
        assertEquals(JobConstants.delete_message, response.getBody());
    }
} 