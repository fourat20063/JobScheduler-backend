package io.adad.schedulerModule.UnitTest.queries;

import io.adad.schedulerModule.adapter.scheduler.JobSchedulerHistoryInMemoryImpl;
import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.JobSchedulerHistoryPort;
import io.adad.schedulerModule.queries.getAllJobsHistory.GetAllJobsHistoryQuery;
import io.adad.schedulerModule.queries.getAllJobsHistory.GetAllJobsHistoryQueryHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.ZonedDateTime;
import java.util.List;

public class GetAllJobsHistoryUnitTests {

    private GetAllJobsHistoryQueryHandler getAllJobsHistoryQueryHandler;
    private JobSchedulerHistoryInMemoryImpl jobSchedulerHistoryInMemoryImpl;

    @BeforeEach
    void setUp() {
        this.jobSchedulerHistoryInMemoryImpl = new JobSchedulerHistoryInMemoryImpl();
        this.jobSchedulerHistoryPort = new JobSchedulerHistoryInMemoryImpl();
        this.getAllJobsHistoryQueryHandler = new GetAllJobsHistoryQueryHandler(jobSchedulerHistoryInMemoryImpl);

    }
    private JobSchedulerHistoryPort  jobSchedulerHistoryPort;
    @Test
    void shouldReturnAllJobs() {
        //given
        final var firstJob =new JobHistory(
                "123e4567-e89b-12d3-a456-426614175000",
                "firstJob",
                ZonedDateTime.now(),
                "FAILED",
                "NullPointerException: Cannot invoke method on null object",
                "java.lang.NullPointerException\n\tat com.example.jobs.ReportJob.run(ReportJob.java:42)\n\tat ...",
                "MANUAL"
        );
        JobHistory secondJob = new JobHistory(
                "123e4567-e89b-12d3-a456-426614174000",
                "secondJob",
                ZonedDateTime.now(),
                "FAILED",
                "NullPointerException: Cannot invoke method on null object",
                "java.lang.NullPointerException\n\tat com.example.jobs.ReportJob.run(ReportJob.java:42)\n\tat ...",
                "MANUAL"
        );

        List<JobHistory> jobs= this.createJobHistory(List.of(firstJob, secondJob));
        final var query = new GetAllJobsHistoryQuery();
        //when
        var queryHandler = getAllJobsHistoryQueryHandler.handle(query);
        //then
        Assertions.assertNotNull(queryHandler);
        Assertions.assertEquals(2, queryHandler.size());
        Assertions.assertEquals("firstJob", queryHandler.get(0).getJobName());
        Assertions.assertEquals("secondJob", queryHandler.get(1).getJobName());

    }

    List<JobHistory>  createJobHistory(List<JobHistory> jobDTOs) {
        return jobSchedulerHistoryInMemoryImpl.createAllJobs(jobDTOs);
    }
}
