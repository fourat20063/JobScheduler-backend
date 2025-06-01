package io.adad.schedulerModule.database;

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
}