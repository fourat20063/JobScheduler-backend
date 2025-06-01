package io.adad.schedulerModule.ports;


import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.domain.JobDTO;

import java.util.List;
import java.util.Optional;

public interface JobPersistencePort {
    void save(JobDTO jobDTO);
    Optional<JobDTO> findByName(String jobName);
    List<JobDTO> findAll();
    void delete(String jobName);
    void updateJob(JobDTO jobDTO);

    void saveDeletedJob(JobDTO jobDTO);
    Optional<JobDTO> findDeletedJobByJobName(String jobName);
    Optional<DeletedJobDTO> findDeletedJobByName(String jobName);

    void deleteDeletedJob(String jobName);

    List<DeletedJobDTO> getAllDeletedJobs();

    long getTotalJobCount();
}