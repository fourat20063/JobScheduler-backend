package io.adad.schedulerModule.e2e.jobrunr;

import io.adad.schedulerModule.adapter.scheduler.jobrunr.JobRunrSchedulerAdapter;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.DeletedScheduledJobsRepositoryPort;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import io.adad.schedulerModule.queries.getAllDeletedJobs.DeletedJobsResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
public class GetAllDeletedJobsJobrunrE2ETests {

    private final String path = "/deletedJobs";

    @Autowired
    private TestRestTemplate restTemplate;
    @Autowired
    private JobRunrSchedulerAdapter jobRunrSchedulerAdapter;
    @Autowired
    private ScheduledJobsRepositoryPort scheduledJobsRepositoryPort;
    @Autowired
    private DeletedScheduledJobsRepositoryPort deletedScheduledJobsRepositoryPort;


    @Test
    void shouldGetAllJobs() {
        // Given
        final var firstJob = new JobDTO("firstJob", "0 * * * *", "est");
        final var secondJob = new JobDTO("secondJob", "* 17 * * *", "test");
        final var thirdJob = new JobDTO("thirdJob", "* 17 * * *", "test");

        this.createJobAndDelete(List.of(firstJob, secondJob, thirdJob));

        // When
        ResponseEntity<List<DeletedJobsResponse>> response = restTemplate.exchange(
                path,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<DeletedJobsResponse>>() {
                }
        );
        // Then
        final var expectedList = List.of(firstJob, secondJob, thirdJob);
        List<DeletedJobsResponse> jobs = response.getBody();
        this.verifyReceivedJobsEqualsToExpectedJobs(jobs.stream().sorted(Comparator.comparing(DeletedJobsResponse::getJobName)).distinct().toList(), expectedList.stream().sorted(Comparator.comparing(JobDTO::getJobName)).toList());
    }


    void createJobAndDelete(List<JobDTO> jobDTOs) {
        jobRunrSchedulerAdapter.schedule(jobDTOs.get(0));
        jobRunrSchedulerAdapter.schedule(jobDTOs.get(1));
        jobRunrSchedulerAdapter.schedule(jobDTOs.get(2));
        deletedScheduledJobsRepositoryPort.create(jobDTOs.get(0));
        deletedScheduledJobsRepositoryPort.create(jobDTOs.get(1));
        deletedScheduledJobsRepositoryPort.create(jobDTOs.get(2));
        scheduledJobsRepositoryPort.delete(jobDTOs.get(0).getJobName());
        scheduledJobsRepositoryPort.delete(jobDTOs.get(1).getJobName());
        scheduledJobsRepositoryPort.delete(jobDTOs.get(2).getJobName());
        jobRunrSchedulerAdapter.deleteSchedule(jobDTOs.get(0).getJobName());
        jobRunrSchedulerAdapter.deleteSchedule(jobDTOs.get(1).getJobName());
        jobRunrSchedulerAdapter.deleteSchedule(jobDTOs.get(2).getJobName());
    }

    void verifyReceivedJobsEqualsToExpectedJobs(List<DeletedJobsResponse> jobs, List<JobDTO> expectedJobs) {
        assertThat(jobs).isNotNull();
        assertThat(jobs.size()).isEqualTo(expectedJobs.size());

        assertThat(jobs.get(0).getJobName()).isEqualTo(expectedJobs.get(0).getJobName());
        assertThat(jobs.get(1).getJobName()).isEqualTo(expectedJobs.get(1).getJobName());

        assertThat(jobs.size()).isEqualTo(expectedJobs.size());
    }
}
