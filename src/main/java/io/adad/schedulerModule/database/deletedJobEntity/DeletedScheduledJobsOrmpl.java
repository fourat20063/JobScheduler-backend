package io.adad.schedulerModule.database.deletedJobEntity;

import io.adad.schedulerModule.database.DeletedJob;
import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.DeletedScheduledJobsRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class DeletedScheduledJobsOrmpl implements DeletedScheduledJobsRepositoryPort {

    private final DeletedScheduledJobsRepository deletedScheduledJobsRepository;

    public DeletedScheduledJobsOrmpl(DeletedScheduledJobsRepository deletedScheduledJobsRepository) {
        this.deletedScheduledJobsRepository = deletedScheduledJobsRepository;
    }

    @Override
    public void create(JobDTO jobDTO) {
        DeletedJob deletedJob = new DeletedJob();
        deletedJob.setJobName(jobDTO.getJobName());
        deletedJob.setCronExpression(jobDTO.getCronExpression());
        deletedJob.setUrl(jobDTO.getUrl());
        deletedJob.setVersion(jobDTO.getVersion());
        deletedJob.setDeletedAt(java.time.ZonedDateTime.now());

        deletedScheduledJobsRepository.save(deletedJob);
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

        deletedScheduledJobsRepository.saveAll(deletedJobs);
    }

    @Override
    public Optional<JobDTO> findDeletedJobByJobName(String jobName){
        try {
            return deletedScheduledJobsRepository.findDeletedJobByJobName(jobName).map(jobDTO -> new JobDTO(
                    jobDTO.getJobName(),
                    jobDTO.getCronExpression(),
                    jobDTO.getUrl(),
                    jobDTO.getVersion()
            ));

        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public Optional<DeletedJobDTO> findDeletedJobByName(String jobName) {
        return deletedScheduledJobsRepository.findDeletedJobByJobName(jobName)
                .map(deletedJob -> new DeletedJobDTO(
                        deletedJob.getJobName(),
                        deletedJob.getCronExpression(),
                        deletedJob.getUrl(),
                        deletedJob.getVersion(),
                        deletedJob.getDeletedAt()
                ));
    }

    @Override
    public void deleteDeletedJob(String jobName) {
        this.deletedScheduledJobsRepository.findDeletedJobByJobName(jobName)
                .ifPresent(this.deletedScheduledJobsRepository::delete);
    }

    @Override
    public List<DeletedJobDTO> findAll() {
        return this.deletedScheduledJobsRepository.findAll().stream()
                .map(deletedJob -> new DeletedJobDTO(
                        deletedJob.getJobName(),
                        deletedJob.getCronExpression(),
                        deletedJob.getUrl(),
                        deletedJob.getVersion(),
                        deletedJob.getDeletedAt()
                ))
                .collect(Collectors.toList());
    }



}
