package io.adad.schedulerModule.commands.scheduleJob;

import io.adad.schedulerModule.domain.JobDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ScheduleJobControllerTest {
    @Mock
    private ScheduleJobCommandHandler commandHandler;
    @InjectMocks
    private ScheduleJobController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testScheduleJob_Success() {
        JobDTO jobDTO = new JobDTO("job1", "0 0 * * *", "http://example.com", 1);
        ResponseEntity<?> response = controller.scheduleJob(jobDTO);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(jobDTO, response.getBody());
    }

    @Test
    void testScheduleJob_Exception() {
        JobDTO jobDTO = new JobDTO("job1", "0 0 * * *", "http://example.com", 1);
        doThrow(new RuntimeException("error")).when(commandHandler).handle(any(ScheduleJobCommand.class));
        ResponseEntity<?> response = controller.scheduleJob(jobDTO);
        assertEquals(500, response.getStatusCodeValue());
        assertTrue(response.getBody().toString().contains("Failed to schedule job"));
    }
} 