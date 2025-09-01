package io.adad.schedulerModule.UnitTest.queries;

import io.adad.schedulerModule.database.jobEntity.ScheduledJobsInMemoryRepository;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import io.adad.schedulerModule.queries.getJob.GetJobQuery;
import io.adad.schedulerModule.queries.getJob.GetJobQueryHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class GetScheduledJobUnitTest {
    private ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;
    private GetJobQueryHandler getJobQueryHandler;

    @BeforeEach
    void setUp() {
        this.scheduledJobsRepositoryPort = new ScheduledJobsInMemoryRepository();
        this.getJobQueryHandler = new GetJobQueryHandler(scheduledJobsRepositoryPort);
    }

    @Test
    void shouldReturnSingleJob() {
        // given
        final var firstJob = new JobDTO("firstJob", "* 5 * * *", "test");
        final var secondJob = new JobDTO("secondJob", "* 17 * * *", "test");
        this.createJob(List.of(firstJob, secondJob));
        final var query = new GetJobQuery("firstJob");

        // when
        var result = getJobQueryHandler.handle(query);

        // then
        Assertions.assertTrue(result.isPresent());
        var job = result.get();
        Assertions.assertEquals("firstJob", job.getJobName());
    }

    @Test
    void shouldReturnEmptyWhenJobNotFound() {
        // given
        final var firstJob = new JobDTO("firstJob", "* 5 * * *", "test");
        this.createJob(List.of(firstJob));
        final var query = new GetJobQuery("nonExistentJob");

        // when
        var result = getJobQueryHandler.handle(query);

        // then
        Assertions.assertTrue(result.isEmpty());
    }


    void createJob(List<JobDTO> jobDTOs) {
        scheduledJobsRepositoryPort.createAll(jobDTOs);
    }


}