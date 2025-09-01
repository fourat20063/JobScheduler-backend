package io.adad.schedulerModule.queries.getAllDeletedJobs;

import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.Objects;

public class DeletedJobsResponse {

    private String jobName;

    @JsonCreator
    public DeletedJobsResponse(String jobName) {
        this.jobName = jobName;
    }

    public String getJobName() {
        return jobName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DeletedJobsResponse that = (DeletedJobsResponse) o;
        return Objects.equals(jobName, that.jobName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobName);
    }

}
