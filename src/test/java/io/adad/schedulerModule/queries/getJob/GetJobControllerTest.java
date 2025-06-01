package io.adad.schedulerModule.queries.getJob;

import io.adad.schedulerModule.domain.JobDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetJobControllerTest {
    @Mock
    private GetJobQueryHandler queryHandler;
    @InjectMocks
    private GetJobController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetJob_Found() {
        JobDTO job = new JobDTO("job1", "0 0 * * *", "http://example.com", 1);
        when(queryHandler.handle(any(GetJobQuery.class))).thenReturn(Optional.of(job));
        ResponseEntity<JobDTO> response = controller.getJob("job1");
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("job1", response.getBody().getJobName());
    }

    @Test
    void testGetJob_NotFound() {
        when(queryHandler.handle(any(GetJobQuery.class))).thenReturn(Optional.empty());
        ResponseEntity<JobDTO> response = controller.getJob("job1");
        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    void testGetJob_Exception() {
        when(queryHandler.handle(any(GetJobQuery.class))).thenThrow(new RuntimeException("error"));
        ResponseEntity<JobDTO> response = controller.getJob("job1");
        assertEquals(500, response.getStatusCodeValue());
    }
} 