package io.adad.schedulerModule.commands.scheduleJob;

public class ScheduleJobCommand {
    private final String jobName;
    private final String cronExpression;
    private final String url;

    public ScheduleJobCommand(String jobName, String cronExpression, String url) {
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
}