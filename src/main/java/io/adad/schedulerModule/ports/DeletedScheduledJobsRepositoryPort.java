package io.adad.schedulerModule.ports;

import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.domain.JobDTO;

import java.util.List;
import java.util.Optional;

public interface DeletedScheduledJobsRepositoryPort {

    void create(JobDTO jobDTO);

    void createAll(List<JobDTO> jobDTOList);
    Optional<JobDTO> findDeletedJobByJobName(String jobName);
    Optional<DeletedJobDTO> findDeletedJobByName(String jobName);

    void deleteDeletedJob(String jobName);

    List<DeletedJobDTO> findAll();
}
