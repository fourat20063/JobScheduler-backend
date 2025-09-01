package io.adad.schedulerModule.database;

import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.JobPersistencePort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class JobPersistenceAdapter implements JobPersistencePort {
    private final JobMetadataRepository jobMetadataRepository;
    private final DeletedJobRepository deletedJobRepository;


    public JobPersistenceAdapter(JobMetadataRepository jobMetadataRepository,DeletedJobRepository deletedJobRepository) {
        this.jobMetadataRepository = jobMetadataRepository;
        this.deletedJobRepository = deletedJobRepository;
    }

    @Override
    public void save(JobDTO jobDTO) {
        JobMetadata jobMetadata = jobMetadataRepository.findByJobName(jobDTO.getJobName())
            .orElse(new JobMetadata());
        
        jobMetadata.setJobName(jobDTO.getJobName());
        jobMetadata.setCronExpression(jobDTO.getCronExpression());
        jobMetadata.setUrl(jobDTO.getUrl());
        jobMetadata.setVersion(jobDTO.getVersion());
        
        jobMetadataRepository.save(jobMetadata);
    }

    @Override
    public Optional<JobDTO> findByName(String jobName) {
        try {
            return jobMetadataRepository.findByJobName(jobName)
                    .map(metadata -> new JobDTO(
                            metadata.getJobName(),
                            metadata.getCronExpression(),
                            metadata.getUrl(),
                            metadata.getVersion()
                    )); // switchIfEmpty
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public List<JobDTO> findAll() {
        return jobMetadataRepository.findAll().stream()
            .map(metadata -> new JobDTO(
                metadata.getJobName(),
                metadata.getCronExpression(),
                metadata.getUrl(),
                metadata.getVersion()
            ))
            .collect(Collectors.toList());
    }

    @Override
    public void delete(String jobName) {
        jobMetadataRepository.findByJobName(jobName)
            .ifPresent(jobMetadataRepository::delete);
    }


   @Override
    public void  updateJob(JobDTO jobDTO){
        Optional<JobMetadata> jobMetadataOptional = jobMetadataRepository.findByJobName(jobDTO.getJobName());
        if (jobMetadataOptional.isPresent()) {
            JobMetadata jobMetadata = jobMetadataOptional.get();
            jobMetadata.setUrl(jobDTO.getUrl());
            jobMetadata.setCronExpression(jobDTO.getCronExpression());
            int newVersion=jobMetadata.getVersion()+1;
            jobMetadata.setVersion(newVersion);
            jobMetadataRepository.save(jobMetadata);
        } else {
            throw new RuntimeException("Job with name " + jobDTO.getJobName() + " not found");
        }

    }

    @Override
    public void saveDeletedJob(JobDTO jobDTO) {
        DeletedJob deletedJob = new DeletedJob();
        deletedJob.setJobName(jobDTO.getJobName());
        deletedJob.setCronExpression(jobDTO.getCronExpression());
        deletedJob.setUrl(jobDTO.getUrl());
        deletedJob.setVersion(jobDTO.getVersion());
        deletedJob.setDeletedAt(java.time.ZonedDateTime.now());

        deletedJobRepository.save(deletedJob);
    }

    @Override
    public Optional<JobDTO> findDeletedJobByJobName(String jobName){
        try {
            return deletedJobRepository.findDeletedJobByJobName(jobName).map(jobDTO -> new JobDTO(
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
    public void deleteDeletedJob(String jobName) {
        deletedJobRepository.findDeletedJobByJobName(jobName)
            .ifPresent(deletedJobRepository::delete);
    }

    @Override
    public List<DeletedJobDTO> getAllDeletedJobs() {
        return deletedJobRepository.findAll().stream()
            .map(deletedJob -> new DeletedJobDTO(
                deletedJob.getJobName(),
                deletedJob.getCronExpression(),
                deletedJob.getUrl(),
                deletedJob.getVersion(),
                deletedJob.getDeletedAt()
            ))
            .collect(Collectors.toList());
    }

    @Override
    public Optional<DeletedJobDTO> findDeletedJobByName(String jobName) {
        return deletedJobRepository.findDeletedJobByJobName(jobName)
            .map(deletedJob -> new DeletedJobDTO(
                deletedJob.getJobName(),
                deletedJob.getCronExpression(),
                deletedJob.getUrl(),
                deletedJob.getVersion(),
                deletedJob.getDeletedAt()
            ));
    }

    @Override
    public long getTotalJobCount() {
        return (int) jobMetadataRepository.count();
    }
}