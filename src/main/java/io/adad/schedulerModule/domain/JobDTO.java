package io.adad.schedulerModule.domain;

import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.Objects;

@NoArgsConstructor
public class JobDTO {
    private  String jobName;
    @Setter
    private String cronExpression;
    @Setter
    private String url;
    @Setter
    private int version;

    public JobDTO(String jobName, String cronExpression, String url) {
        this.jobName = jobName;
        this.cronExpression = cronExpression;
        this.url = url;
        this.version = 1;
    }

    public JobDTO(String jobName, String cronExpression, String url, int version) {
        this.jobName = jobName;
        this.cronExpression = cronExpression;
        this.url = url;
        this.version = version;
    }

    public String getJobName() {
        return jobName;
    }

    public String getCronExpression() {
        return cronExpression;
    }

    public String getUrl() {
        return url;
    }

    public int getVersion() {
        return version;
    }

}