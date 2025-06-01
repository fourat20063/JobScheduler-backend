package io.adad.schedulerModule.queries.getAllJobsHistory;

import io.adad.schedulerModule.domain.JobHistory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetAllJobsHistoryControllerTest {
    @Mock
    private GetAllJobsHistoryQueryHandler queryHandler;
    @InjectMocks
    private GetAllJobsHistoryController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllJobsHistory() {
        JobHistory job1 = mock(JobHistory.class);
        JobHistory job2 = mock(JobHistory.class);
        List<JobHistory> jobs = Arrays.asList(job1, job2);
        when(queryHandler.handle(any(GetAllJobsHistoryQuery.class))).thenReturn(jobs);
        List<JobHistory> result = controller.getAllJobsHistory();
        assertEquals(2, result.size());
    }
} 