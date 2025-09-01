package io.adad.schedulerModule.UnitTest.queries;

import io.adad.schedulerModule.database.deletedJobEntity.DeletedScheduledJobsInMemoryRepository;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.DeletedScheduledJobsRepositoryPort;
import io.adad.schedulerModule.queries.getDeletedJob.GetDeletedJobQuery;
import io.adad.schedulerModule.queries.getDeletedJob.GetDeletedJobQueryHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class GetDeletedJobUnitTest {

    private DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort;
    private GetDeletedJobQueryHandler getDeletedJobQueryHandler;

    @BeforeEach
    void setUp() {
        this.deletedScheduledJobsRepositoryPort = new DeletedScheduledJobsInMemoryRepository();
        this.getDeletedJobQueryHandler = new GetDeletedJobQueryHandler(deletedScheduledJobsRepositoryPort);
    }

    @Test
    void shouldReturnSingleJob() {
        // given
        final var firstJob = new JobDTO("firstJob", "* 5 * * *", "test");
        final var secondJob = new JobDTO("secondJob", "* 17 * * *", "test");
        this.createDeletedJob(List.of(firstJob, secondJob));
        final var query = new GetDeletedJobQuery("firstJob");

        // when
        var result = getDeletedJobQueryHandler.handle(query);

        // then
        Assertions.assertTrue(result.isPresent());
        var job = result.get();
        Assertions.assertEquals("firstJob", job.getJobName());
    }

    @Test
    void shouldReturnEmptyWhenJobNotFound() {
        // given
        final var firstJob = new JobDTO("firstJob", "* 5 * * *", "test");
        this.createDeletedJob(List.of(firstJob));
        final var query = new GetDeletedJobQuery("nonExistentJob");

        // when
        var result = getDeletedJobQueryHandler.handle(query);

        // then
        Assertions.assertTrue(result.isEmpty());
    }


    void createDeletedJob(List<JobDTO> jobDTOs) {
        deletedScheduledJobsRepositoryPort.createAll(jobDTOs);
    }


}
