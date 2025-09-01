package io.adad.schedulerModule.e2e.quartz;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import io.adad.schedulerModule.queries.getAllScheduledJobs.ScheduledJobResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
public class GetJobQuartzTests {

    private final String path = "/jobs/get";
    @Autowired
    private ScheduledJobsRepositoryPort scheduledJobsRepository;
    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldFindJobByName() {
        // Given
        final var targetJob = new JobDTO("targetJob", "0 15 10 * * ?", "test");
        final var otherJob = new JobDTO("otherJob", "0 15 10 * * ?", "test");

        this.createJob(List.of(targetJob, otherJob));

        // When
        ResponseEntity<ScheduledJobResponse> response = restTemplate.exchange(
                path + "/targetJob", // or however your endpoint is structured
                HttpMethod.GET,
                null,
                ScheduledJobResponse.class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        ScheduledJobResponse foundJob = response.getBody();
        assertThat(foundJob).isNotNull();
        assertThat(foundJob.getJobName()).isEqualTo("targetJob");
        assertThat(foundJob.getCronExpression()).isEqualTo("0 15 10 * * ?");
        assertThat(foundJob.getUrl()).isEqualTo("test");
    }

    @Test
    void shouldReturnNotFoundWhenJobDoesNotExist() {
        // Given - no jobs created

        // When
        ResponseEntity<ScheduledJobResponse> response = restTemplate.exchange(
                path + "/nonExistentJob",
                HttpMethod.GET,
                null,
                ScheduledJobResponse.class
        );

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    void createJob(List<JobDTO> jobDTOs) {
        scheduledJobsRepository.createAll(jobDTOs);
    }
}
