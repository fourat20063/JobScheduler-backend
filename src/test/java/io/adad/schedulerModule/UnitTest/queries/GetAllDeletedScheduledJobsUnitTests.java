package io.adad.schedulerModule.UnitTest.queries;

import io.adad.schedulerModule.database.deletedJobEntity.DeletedScheduledJobsInMemoryRepository;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.DeletedScheduledJobsRepositoryPort;
import io.adad.schedulerModule.queries.getAllDeletedJobs.GetAllDeletedJobsQuery;
import io.adad.schedulerModule.queries.getAllDeletedJobs.GetAllDeletedJobsQueryHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class GetAllDeletedScheduledJobsUnitTests {

    private DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort;
    private GetAllDeletedJobsQueryHandler getAllDeletedJobsQueryHandler;

    @BeforeEach
    void setUp() {
        this.deletedScheduledJobsRepositoryPort = new DeletedScheduledJobsInMemoryRepository();
        this.getAllDeletedJobsQueryHandler = new GetAllDeletedJobsQueryHandler(deletedScheduledJobsRepositoryPort);
    }

    @Test
    void shouldReturnAllJobs() {
        //given
        final var firstJob = new JobDTO("firstJob", "* 5 * * *", "test");
        final var secondJob = new JobDTO("secondJob", "* 17 * * *", "test");
        this.createDeletedJob(List.of(firstJob, secondJob));
        final var query = new GetAllDeletedJobsQuery();
        //when
        var queryHandler = getAllDeletedJobsQueryHandler.handle(query);
        //then
        Assertions.assertNotNull(queryHandler);
        Assertions.assertEquals(2, queryHandler.size());
        Assertions.assertEquals("firstJob", queryHandler.get(0).getJobName());
        Assertions.assertEquals("secondJob", queryHandler.get(1).getJobName());

    }

    void createDeletedJob(List<JobDTO> jobDTOs) {
        deletedScheduledJobsRepositoryPort.createAll(jobDTOs);
    }
}
