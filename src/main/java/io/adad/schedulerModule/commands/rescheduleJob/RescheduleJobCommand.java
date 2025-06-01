package io.adad.schedulerModule.commands.rescheduleJob;

public class RescheduleJobCommand {

    private final String jobName;


    public RescheduleJobCommand(String jobName) {
        this.jobName = jobName;

    }

    public String getJobName() {
        return jobName;
    }


}
