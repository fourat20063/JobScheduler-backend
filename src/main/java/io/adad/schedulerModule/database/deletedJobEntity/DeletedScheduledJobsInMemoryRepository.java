package io.adad.schedulerModule.database.deletedJobEntity;



import io.adad.schedulerModule.database.DeletedJob;
import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.DeletedScheduledJobsRepositoryPort;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DeletedScheduledJobsInMemoryRepository implements DeletedScheduledJobsRepositoryPort {

    private List<DeletedJobDTO> savedEntities = new ArrayList<>();

    @Override
    public void create(JobDTO jobDTO) {
        DeletedJob deletedJob = new DeletedJob();
        deletedJob.setJobName(jobDTO.getJobName());
        deletedJob.setCronExpression(jobDTO.getCronExpression());
        deletedJob.setUrl(jobDTO.getUrl());
        deletedJob.setVersion(jobDTO.getVersion());
        deletedJob.setDeletedAt(java.time.ZonedDateTime.now());

        savedEntities.add(deletedJob.toDTO());
    }

    @Override
    public void createAll(List<JobDTO> jobDTOList) {
        List<DeletedJob> deletedJobs = jobDTOList.stream()
                .map(jobDTO -> {
                    DeletedJob deletedJob = new DeletedJob();
                    deletedJob.setJobName(jobDTO.getJobName());
                    deletedJob.setCronExpression(jobDTO.getCronExpression());
                    deletedJob.setUrl(jobDTO.getUrl());
                    deletedJob.setVersion(jobDTO.getVersion());
                    deletedJob.setDeletedAt(java.time.ZonedDateTime.now());
                    return deletedJob;
                })
                .toList();

        savedEntities.addAll(deletedJobs.stream().map(DeletedJob::toDTO).toList());
    }

    @Override
    public Optional<JobDTO> findDeletedJobByJobName(String jobName) {
        return savedEntities.stream()
                .filter(deletedJob -> deletedJob.getJobName().equals(jobName))
                .findFirst()
                .map(deletedJob -> new JobDTO(
                        deletedJob.getJobName(),
                        deletedJob.getCronExpression(),
                        deletedJob.getUrl(),
                        deletedJob.getVersion()
                ));
    }

    @Override
    public Optional<DeletedJobDTO> findDeletedJobByName(String jobName) {
        return savedEntities.stream()
                .filter(deletedJob -> deletedJob.getJobName().equals(jobName))
                .findFirst();
    }

    @Override
    public void deleteDeletedJob(String jobName) {
        savedEntities.removeIf(deletedJob -> deletedJob.getJobName().equals(jobName));
    }

    @Override
    public List<DeletedJobDTO> findAll() {
        return  savedEntities.stream().toList();
    }


}
