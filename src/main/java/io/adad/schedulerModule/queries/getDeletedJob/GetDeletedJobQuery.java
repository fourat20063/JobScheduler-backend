package io.adad.schedulerModule.queries.getDeletedJob;

public class GetDeletedJobQuery {
    private String jobName;

    public GetDeletedJobQuery(String jobName) {
        this.jobName = jobName;
    }

    public String getJobName() {
        return jobName;
    }
    public void setJobName(String jobName) {
        this.jobName = jobName;
    }
}
