package io.adad.schedulerModule.e2e.quartz;

import io.adad.schedulerModule.adapter.scheduler.quartz.QuartzSchedulerAdapter;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobSchedulerPort;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import io.adad.schedulerModule.queries.getAllJobsHistory.ScheduledJobsHistoryResponse;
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
public class GetAllJobsHistoryQuartzE2ETests {

    private final String path = "/jobsHistory";
    @Autowired
    private QuartzSchedulerAdapter quartzSchedulerAdapter;
    @Autowired
    private JobSchedulerPort jobScheduler;
    @Autowired
    private TestRestTemplate restTemplate;
    @Autowired
    private ScheduledJobsRepositoryPort scheduledJobsRepository;

    @Test
    void shouldGetAllJobsHistory() throws InterruptedException {
        //given
        final var firstJob = new JobDTO("firstJob", "0 15 10 * * ?", "http://example.com/job1");
        final var secondJob = new JobDTO("secondJob", "0 15 10 * * ?", "http://example.com/job2");
        final var thirdJob = new JobDTO("thirdJob", "0 15 10 * * ?", "http://example.com/job3");
        this.createJob(List.of(firstJob, secondJob, thirdJob));

        //when
        jobScheduler.triggerJob(firstJob.getJobName());
        jobScheduler.triggerJob(secondJob.getJobName());
        List<ScheduledJobsHistoryResponse> jobs = waitForJobsHistory(2, 60); // wait for up to 60 seconds for 2 jobs
        final var expectedList = List.of(firstJob, secondJob);
        this.verifyReceivedJobsEqualsToExpectedJobs(jobs.stream().sorted(Comparator.comparing(ScheduledJobsHistoryResponse::getJobName)).distinct().toList(), expectedList.stream().sorted(Comparator.comparing(JobDTO::getJobName)).toList());



    }
    void createJob(List<JobDTO> jobDTOs) {
        quartzSchedulerAdapter.schedule(jobDTOs.get(0));
        scheduledJobsRepository.create(jobDTOs.get(0));
        quartzSchedulerAdapter.schedule(jobDTOs.get(1));
        scheduledJobsRepository.create(jobDTOs.get(1));
        quartzSchedulerAdapter.schedule(jobDTOs.get(2));
        scheduledJobsRepository.create(jobDTOs.get(2));
    }
    void verifyReceivedJobsEqualsToExpectedJobs(List<ScheduledJobsHistoryResponse> jobs, List<JobDTO> expectedJobs) {
        assertThat(jobs).isNotNull();
        assertThat(jobs.size()).isEqualTo(expectedJobs.size());

        assertThat(jobs.get(0).getJobName()).isEqualTo(expectedJobs.get(0).getJobName());
        assertThat(jobs.get(1).getJobName()).isEqualTo(expectedJobs.get(1).getJobName());

        assertThat(jobs.size()).isEqualTo(expectedJobs.size());
    }

    private List<ScheduledJobsHistoryResponse> waitForJobsHistory(int expectedSize, int maxWaitSeconds) {
        int waited = 0;
        while (waited < maxWaitSeconds) {
            ResponseEntity<List<ScheduledJobsHistoryResponse>> response = restTemplate.exchange(
                    path,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<>() {}
            );
            List<ScheduledJobsHistoryResponse> jobs = response.getBody();
            if (jobs != null && jobs.size() >= expectedSize) {
                return jobs;
            }
            try {
                Thread.sleep(2000); // wait 2 seconds before retry
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
            waited += 2;
        }
        throw new RuntimeException("Timed out waiting for job history");
    }
}
