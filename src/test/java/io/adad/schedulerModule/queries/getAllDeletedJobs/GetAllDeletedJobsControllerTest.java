package io.adad.schedulerModule.queries.getAllDeletedJobs;

import io.adad.schedulerModule.domain.DeletedJobDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetAllDeletedJobsControllerTest {
    @Mock
    private GetAllDeletedJobsQueryHandler queryHandler;
    @InjectMocks
    private GetAllDeletedJobsController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllDeletedJobs() {
        DeletedJobDTO job1 = new DeletedJobDTO("job1", "0 0 * * *", "http://example.com", 1, ZonedDateTime.now());
        DeletedJobDTO job2 = new DeletedJobDTO("job2", "0 5 * * *", "http://example.org", 2, ZonedDateTime.now());
        List<DeletedJobDTO> jobs = Arrays.asList(job1, job2);
        when(queryHandler.handle(any(GetAllDeletedJobsQuery.class))).thenReturn(jobs);
        List<DeletedJobDTO> result = controller.getAllDeletedJobs();
        assertEquals(2, result.size());
        assertEquals("job1", result.get(0).getJobName());
        assertEquals("job2", result.get(1).getJobName());
    }
} 