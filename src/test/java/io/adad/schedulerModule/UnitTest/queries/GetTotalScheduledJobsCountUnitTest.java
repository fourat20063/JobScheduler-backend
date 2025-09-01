package io.adad.schedulerModule.UnitTest.queries;

import io.adad.schedulerModule.database.jobEntity.ScheduledJobsInMemoryRepository;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import io.adad.schedulerModule.queries.getAllScheduledJobs.GetAllJobsQuery;
import io.adad.schedulerModule.queries.getAllScheduledJobs.GetAllJobsQueryHandler;
import io.adad.schedulerModule.queries.getCountJobsDashboard.GetTotalJobCountQuery;
import io.adad.schedulerModule.queries.getCountJobsDashboard.GetTotalJobCountQueryHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class GetTotalScheduledJobsCountUnitTest {

    private ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;
    private GetTotalJobCountQueryHandler getTotalJobCountQueryHandler;

    @BeforeEach
    void setUp() {
        this.scheduledJobsRepositoryPort = new ScheduledJobsInMemoryRepository();
        this.getTotalJobCountQueryHandler = new GetTotalJobCountQueryHandler(scheduledJobsRepositoryPort);
    }

    @Test
    void shouldReturnNumberOfJobs() {
        //given
        final var firstJob = new JobDTO("firstJob", "* 5 * * *", "test");
        final var secondJob = new JobDTO("secondJob", "* 17 * * *", "test");
        this.createJob(List.of(firstJob, secondJob));
        final var query = new GetTotalJobCountQuery();
        //when
        var queryHandler = getTotalJobCountQueryHandler.handle(query);
        //then
        Assertions.assertNotNull(queryHandler);
        Assertions.assertEquals(2, queryHandler);

    }

    void createJob(List<JobDTO> jobDTOs) {
        scheduledJobsRepositoryPort.createAll(jobDTOs);
    }
}
