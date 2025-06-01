package io.adad.schedulerModule.database;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Entity
@Table(name = "job_history")
@Getter
@Setter
public class JobHistoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "job_name")
    private String jobName;

    @Column(name = "runned_at")
    private ZonedDateTime runnedAt;

    @Column(name = "state")
    private String state;

    @Column(name = "exception_message", length = 1000)
    private String exceptionMessage;

    @Column(name = "stack_trace", length = 4000)
    private String stackTrace;

    @Column(name = "trigger_type")
    private String triggerType; // "MANUAL" or "AUTOMATIC"
} 