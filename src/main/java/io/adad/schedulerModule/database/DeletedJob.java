package io.adad.schedulerModule.database;

import io.adad.schedulerModule.domain.DeletedJobDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Entity
@Table(name = "deleted_jobs")
@Getter
@Setter
public class DeletedJob {

    @Id
    private String jobName;

    @Column(nullable = false)
    private String cronExpression;

    @Column(nullable = false)
    private String url;

    @Column(nullable = false)
    private int version ;

    @Column(nullable = false)
    private ZonedDateTime deletedAt;

    public DeletedJob() {
        // Default constructor for JPA
    }
    public DeletedJob(String jobName, String cronExpression, String url, int version, ZonedDateTime deletedAt) {
        this.jobName = jobName;
        this.cronExpression = cronExpression;
        this.url = url;
        this.version = version;
        this.deletedAt = deletedAt;
    }

    public DeletedJobDTO toDTO() {
        return new DeletedJobDTO(
                this.getJobName(),
                this.getCronExpression(),
                this.getUrl(),
                this.getVersion(),
                this.getDeletedAt()
        );
    }


}
