package io.adad.schedulerModule.ports;

import io.adad.schedulerModule.domain.JobDTO;
import io.adad.schedulerModule.domain.JobDisplay;

import java.util.List;

public interface JobSchedulerPort {
    void schedule(JobDTO jobDTO);

    void deleteSchedule(String jobName);
    void updateJob(JobDTO jobDTO);
    void triggerJob(String jobName);

    List<JobDisplay> getAllJobDisplays();

    void reschedule(String jobName);
}
