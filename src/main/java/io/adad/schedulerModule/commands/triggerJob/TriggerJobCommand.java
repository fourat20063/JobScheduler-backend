package io.adad.schedulerModule.commands.triggerJob;

public class TriggerJobCommand {
    private final String jobName;

    public  TriggerJobCommand(String jobName ){
        this.jobName=jobName;
    }
    public String getJobName() {
        return jobName;
    }
}
