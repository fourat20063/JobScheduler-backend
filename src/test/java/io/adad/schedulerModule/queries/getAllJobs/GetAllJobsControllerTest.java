package io.adad.schedulerModule.queries.getAllJobs;

import io.adad.schedulerModule.domain.JobDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetAllJobsControllerTest {
    @Mock
    private GetAllJobsQueryHandler queryHandler;
    @InjectMocks
    private GetAllJobsController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllJobs() {
        JobDTO job1 = new JobDTO("job1", "0 0 * * *", "http://example.com", 1);
        JobDTO job2 = new JobDTO("job2", "0 5 * * *", "http://example.org", 2);
        List<JobDTO> jobs = Arrays.asList(job1, job2);

        when(queryHandler.handle(any(GetAllJobsQuery.class))).thenReturn(jobs);
        List<JobDTO> result = controller.getAllJobs();
        assertEquals(2, result.size());
        assertEquals("job1", result.get(0).getJobName());
        assertEquals("job2", result.get(1).getJobName());
    }
} 