package io.adad.schedulerModule.e2e.jobrunr;

import io.adad.schedulerModule.adapter.scheduler.jobrunr.JobRunrSchedulerAdapter;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import io.adad.schedulerModule.queries.getAllScheduledJobs.ScheduledJobResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
public class GetAllScheduledJobsJobrunrE2ETests {

    private final String path = "/alljobs";
    @Autowired
    private ScheduledJobsRepositoryPort scheduledJobsRepository;
    @Autowired
    private TestRestTemplate restTemplate;
    @Autowired
    private JobRunrSchedulerAdapter jobRunrSchedulerAdapter;


    @Test
    void shouldGetAllJobs() {
        // Given
        final var firstJob = new JobDTO("firstJob", "0 * * * *", "est");
        final var secondJob = new JobDTO("secondJob", "* 17 * * *", "test");
        final var thirdJob = new JobDTO("thirdJob", "* 17 * * *", "test");

        this.createJob(List.of(firstJob, secondJob, thirdJob));
        // When
        ResponseEntity<List<ScheduledJobResponse>> response = restTemplate.exchange(
                path,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ScheduledJobResponse>>() {}
        );
        // Then
        final var expectedList = List.of(firstJob, secondJob, thirdJob);
        List<ScheduledJobResponse> jobs = response.getBody();
        this.verifyReceivedJobsEqualsToExpectedJobs(jobs, expectedList);
    }

    void createJob(List<JobDTO> jobDTOs) {
        jobRunrSchedulerAdapter.schedule(jobDTOs.get(0));
        scheduledJobsRepository.create(jobDTOs.get(0));
        jobRunrSchedulerAdapter.schedule(jobDTOs.get(1));
        scheduledJobsRepository.create(jobDTOs.get(1));
        jobRunrSchedulerAdapter.schedule(jobDTOs.get(2));
        scheduledJobsRepository.create(jobDTOs.get(2));
    }
    void verifyReceivedJobsEqualsToExpectedJobs(List<ScheduledJobResponse> jobs, List<JobDTO> expectedJobs) {
        assertThat(jobs).isEqualTo(expectedJobs.stream()
                .map(job -> new ScheduledJobResponse(
                        job.getJobName(),
                        job.getCronExpression(),
                        job.getUrl())
                ).toList());
        }
    }




