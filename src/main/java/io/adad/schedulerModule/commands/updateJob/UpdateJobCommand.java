package io.adad.schedulerModule.commands.updateJob;


public class UpdateJobCommand {
    private final String jobName;
    private final String url;
    private final String cron;

    public UpdateJobCommand(String jobName, String url, String cron) {
        this.jobName = jobName;
        this.url = url;
        this.cron=cron;
    }

    public String getJobName() {
        return jobName;
    }

    public String getUrl() {
        return url;
    }

    public String getCron() { return cron; }
}