package io.adad.schedulerModule.database;

import io.adad.schedulerModule.domain.JobDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "job_metadata")
@Getter
@Setter
public class JobMetadata {

    @Id
    private String jobName;

    @Column(nullable = false)
    private String cronExpression;

    @Column(nullable = false)
    private String url;

    @Column(nullable = false)
    private int version = 1;

    public JobMetadata(JobDTO jobDTO) {
        this.jobName = jobDTO.getJobName();
        this.cronExpression = jobDTO.getCronExpression();
        this.url = jobDTO.getUrl();
        this.version = jobDTO.getVersion();
    }
    public JobMetadata() {
        // Default constructor for JPA
    }
}