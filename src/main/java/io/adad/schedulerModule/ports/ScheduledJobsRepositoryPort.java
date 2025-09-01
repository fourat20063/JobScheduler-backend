package io.adad.schedulerModule.ports;

import io.adad.schedulerModule.domain.JobDTO;
import java.util.List;
import java.util.Optional;



public interface ScheduledJobsRepositoryPort {
    void createAll(List<JobDTO> jobDTOList);
    void create(JobDTO jobDTO);
    List<JobDTO> findAll();
    Optional<JobDTO> findByName(String jobName);
    void delete(String jobName);
    void updateJob(JobDTO jobDTO);
    long getTotalJobCount();

}
