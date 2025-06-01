package io.adad.schedulerModule.commands.rescheduleJob;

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

class RescheduleJobControllerTest {
    @Mock
    private RescheduleJobCommandHandler commandHandler;
    @InjectMocks
    private RescheduleJobController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRescheduleJob_Success() {
        ResponseEntity<ResponseDTO> response = controller.rescheduleJob("job1");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(JobConstants.reschedule_message, response.getBody());
    }

    @Test
    void testRescheduleJob_Exception() {
        doThrow(new RuntimeException("error")).when(commandHandler).handle(any(RescheduleJobCommand.class));
        ResponseEntity<ResponseDTO> response = controller.rescheduleJob("job1");
        assertEquals(500, response.getStatusCodeValue());
        assertEquals(JobConstants.reschedule_message, response.getBody());
    }
} 