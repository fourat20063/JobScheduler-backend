package io.adad.schedulerModule.queries.getAllJobDisplay;

import io.adad.schedulerModule.domain.JobDisplay;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetAllJobsDisplayControllerTest {
    @Mock
    private GetAllJobsDisplayQueryHandler queryHandler;
    @InjectMocks
    private GetAllJobsDisplayController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllJobs() {
        JobDisplay job1 = mock(JobDisplay.class);
        JobDisplay job2 = mock(JobDisplay.class);
        List<JobDisplay> jobs = Arrays.asList(job1, job2);
        when(queryHandler.handle(any(GetAllJobsDisplayQuery.class))).thenReturn(jobs);
        List<JobDisplay> result = controller.getAllJobs();
        assertEquals(2, result.size());
    }
} 