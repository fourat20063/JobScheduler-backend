package io.adad.schedulerModule.database.jobEntity;

import io.adad.schedulerModule.database.JobMetadata;
import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.ports.ScheduledJobsRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ScheduledJobsOrmImpl implements ScheduledJobsRepositoryPort {
    private final ScheduledJobsRepository scheduledJobsRepository;




    public ScheduledJobsOrmImpl(ScheduledJobsRepository scheduledJobsRepository) {
        this.scheduledJobsRepository = scheduledJobsRepository;
    }

    @Override
    public void create(JobDTO jobDTO) {
        JobMetadata jobMetadata = this.scheduledJobsRepository.findByJobName(jobDTO.getJobName())
                .orElse(new JobMetadata());

        jobMetadata.setJobName(jobDTO.getJobName());
        jobMetadata.setCronExpression(jobDTO.getCronExpression());
        jobMetadata.setUrl(jobDTO.getUrl());
        jobMetadata.setVersion(jobDTO.getVersion());

        this.scheduledJobsRepository.save(jobMetadata);
    }
    @Override
    public void createAll(List<JobDTO> jobDTOList) {
        this.scheduledJobsRepository.saveAll(
                jobDTOList.stream()
                        .map(JobMetadata::new)
                        .toList()
        );
    }

    @Override
    public List<JobDTO> findAll() {
        return this.scheduledJobsRepository.findAll().stream()
                .map(metadata -> new JobDTO(
                        metadata.getJobName(),
                        metadata.getCronExpression(),
                        metadata.getUrl(),
                        metadata.getVersion()
                )).toList();
    }

    @Override
    public Optional<JobDTO> findByName(String jobName) {
        return this.scheduledJobsRepository.findById(jobName)
                .map(metadata -> new JobDTO(
                        metadata.getJobName(),
                        metadata.getCronExpression(),
                        metadata.getUrl(),
                        metadata.getVersion()
                ));
    }

    @Override
    public void delete(String jobName) {
        this.scheduledJobsRepository.findByJobName(jobName)
                .ifPresent(scheduledJobsRepository::delete);
    }

    @Override
    public void  updateJob(JobDTO jobDTO){
        Optional<JobMetadata> jobMetadataOptional = this.scheduledJobsRepository.findByJobName(jobDTO.getJobName());
        if (jobMetadataOptional.isPresent()) {
            JobMetadata jobMetadata = jobMetadataOptional.get();
            jobMetadata.setUrl(jobDTO.getUrl());
            jobMetadata.setCronExpression(jobDTO.getCronExpression());
            int newVersion=jobMetadata.getVersion()+1;
            jobMetadata.setVersion(newVersion);
            scheduledJobsRepository.save(jobMetadata);
        } else {
            throw new RuntimeException("Job with name " + jobDTO.getJobName() + " not found");
        }

    }

    @Override
    public long getTotalJobCount() {
        return (int) scheduledJobsRepository.count();
    }

}
