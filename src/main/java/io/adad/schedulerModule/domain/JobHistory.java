package io.adad.schedulerModule.domain;

import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class JobHistory {
    private String id;
    private String jobName;
    private ZonedDateTime runnedAt;
    private String state;
    private String exceptionMessage;
    private String stackTrace;
    private String triggerType;

    public JobHistory(String id, String jobName, ZonedDateTime runnedAt, String state, 
                     String exceptionMessage, String stackTrace, String triggerType) {
        this.id = id;
        this.jobName = jobName;
        this.runnedAt = runnedAt;
        this.state = state;
        this.exceptionMessage = exceptionMessage;
        this.stackTrace = stackTrace;
        this.triggerType = triggerType;
    }
}
