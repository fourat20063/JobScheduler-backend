package io.adad.schedulerModule.queries.getJob;

public class GetJobQuery {
    private final String jobName;

    public GetJobQuery(String jobName){
        this.jobName=jobName;
    }

    public String getJobName() {
        return jobName;
    }
}
