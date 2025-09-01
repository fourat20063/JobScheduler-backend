package io.adad.schedulerModule.queries.getAllJobsHistory;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true) // Ignore les champs non mappés
public class ScheduledJobsHistoryResponse {

    private String jobName;

    @JsonCreator
    public ScheduledJobsHistoryResponse(String jobName) {
        this.jobName = jobName;
    }

    public String getJobName() {
        return jobName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ScheduledJobsHistoryResponse that = (ScheduledJobsHistoryResponse) o;
        return Objects.equals(jobName, that.jobName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobName);
    }
}
