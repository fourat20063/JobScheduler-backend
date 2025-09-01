package io.adad.schedulerModule.queries.getAllScheduledJobs;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Objects;

public class ScheduledJobResponse {

    private String jobName;
    private String cronExpression;
    private String url;


    @JsonCreator
    public ScheduledJobResponse(String jobName, String cronExpression, String url) {
        this.jobName = jobName;
        this.cronExpression = cronExpression;
        this.url = url;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ScheduledJobResponse that = (ScheduledJobResponse) o;
        return Objects.equals(jobName, that.jobName) && Objects.equals(cronExpression, that.cronExpression) && Objects.equals(url, that.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobName, cronExpression, url);
    }
}
