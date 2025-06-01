package io.adad.schedulerModule.commands.updateJob;

import io.adad.schedulerModule.domain.JobDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UpdateJobControllerTest {
    @Mock
    private UpdateJobCommandHandler commandHandler;
    @InjectMocks
    private UpdateJobController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testUpdateJob_Success() {
        JobDTO jobDTO = new JobDTO("job1", "0 0 * * *", "http://example.com", 1);
        ResponseEntity<?> response = controller.updateJob(jobDTO);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(jobDTO, response.getBody());
    }

    @Test
    void testUpdateJob_Exception() {
        JobDTO jobDTO = new JobDTO("job1", "0 0 * * *", "http://example.com", 1);
        doThrow(new RuntimeException("error")).when(commandHandler).handle(any(UpdateJobCommand.class));
        ResponseEntity<?> response = controller.updateJob(jobDTO);
        assertEquals(500, response.getStatusCodeValue());
        assertTrue(response.getBody().toString().contains("Failed to update job"));
    }
} 