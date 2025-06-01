package io.adad.schedulerModule.ports;

import io.adad.schedulerModule.domain.JobHistory;

import java.util.List;

public interface JobSchedulerHistoryPort {
     List<JobHistory> getAllJobHistory();

     List<JobHistory> getJobHistoryByState(String state);

     List<JobHistory> getJobHistoryByName(String name);

     List<JobHistory> getLastJobsHistory();
}
