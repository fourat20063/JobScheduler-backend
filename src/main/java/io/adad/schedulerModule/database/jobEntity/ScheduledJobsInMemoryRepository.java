package io.adad.schedulerModule.database.jobEntity;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ScheduledJobsInMemoryRepository implements ScheduledJobsRepositoryPort {

    private List<JobDTO> savedEntities = new ArrayList<>();

    @Override
    public void createAll(List<JobDTO> jobDTOList ) {
        savedEntities.addAll(jobDTOList);

    }

    @Override
    public void create(JobDTO jobDTO) {
        // Implementation for creating a single job
        savedEntities.add(jobDTO);
    }

    @Override
    public List<JobDTO> findAll() {
        // Implementation for finding all jobs
        return savedEntities.stream().toList();
    }

    @Override
    public Optional<JobDTO> findByName(String jobName) {
        // Implementation for finding a job by name
        return savedEntities.stream()
                .filter(job -> job.getJobName().equals(jobName))
                .findFirst();
    }

    @Override
    public void delete(String jobName) {
        // Implementation for deleting a job by name
        savedEntities.removeIf(job -> job.getJobName().equals(jobName));
    }

    @Override
    public void updateJob(JobDTO jobDTO) {
        // Implementation for updating a job
        savedEntities.removeIf(job -> job.getJobName().equals(jobDTO.getJobName()));
        savedEntities.add(jobDTO);
    }

    @Override
    public long getTotalJobCount() {
        // Implementation for getting the total job count
        return savedEntities.size();
    }



}
