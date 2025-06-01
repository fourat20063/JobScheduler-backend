package io.adad.schedulerModule.domain;

import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Setter
@Getter
public class DeletedJobDTO {

    private final String jobName;

    private String cronExpression;

    private String url;

    private int version;

    private ZonedDateTime deletedAt;

    public DeletedJobDTO(String jobName, String cronExpression, String url,int version ,ZonedDateTime deletedAt) {
        this.jobName = jobName;
        this.cronExpression = cronExpression;
        this.url = url;
        this.version = version;
        this.deletedAt = deletedAt;
    }


}
