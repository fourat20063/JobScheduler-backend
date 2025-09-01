package io.adad.schedulerModule.UnitTest.queries;

import io.adad.schedulerModule.database.jobEntity.ScheduledJobsInMemoryRepository;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import io.adad.schedulerModule.queries.getAllScheduledJobs.GetAllJobsQuery;
import io.adad.schedulerModule.queries.getAllScheduledJobs.GetAllJobsQueryHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class GetAllScheduledJobsUnitTest {

    private ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;
    private GetAllJobsQueryHandler getAllJobsQueryHandler;

    @BeforeEach
    void setUp() {
        this.scheduledJobsRepositoryPort = new ScheduledJobsInMemoryRepository();
        this.getAllJobsQueryHandler = new GetAllJobsQueryHandler(scheduledJobsRepositoryPort);
    }

    @Test
    void shouldReturnAllJobs() {
        //given
        final var firstJob = new JobDTO("firstJob", "* 5 * * *", "test");
        final var secondJob = new JobDTO("secondJob", "* 17 * * *", "test");
        this.createJob(List.of(firstJob, secondJob));
        final var query = new GetAllJobsQuery();
        //when
        var receivedJobs = getAllJobsQueryHandler.handle(query);
        //then
        Assertions.assertNotNull(receivedJobs);
        Assertions.assertEquals(2, receivedJobs.size());
        Assertions.assertEquals("firstJob", receivedJobs.get(0).getJobName());
        Assertions.assertEquals("secondJob", receivedJobs.get(1).getJobName());

    }

    void createJob(List<JobDTO> jobDTOs) {
        scheduledJobsRepositoryPort.createAll(jobDTOs);
    }
}
