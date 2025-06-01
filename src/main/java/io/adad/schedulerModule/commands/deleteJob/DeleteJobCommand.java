package io.adad.schedulerModule.commands.deleteJob;

public class DeleteJobCommand {
    private final String jobName;

    public DeleteJobCommand(String jobName) {
        this.jobName = jobName;
    }

    public String getJobName() {
        return jobName;
    }
}