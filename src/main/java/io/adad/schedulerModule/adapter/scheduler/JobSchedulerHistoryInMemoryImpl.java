package io.adad.schedulerModule.adapter.scheduler;

import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.JobSchedulerHistoryPort;

import java.util.ArrayList;
import java.util.List;

public class JobSchedulerHistoryInMemoryImpl implements JobSchedulerHistoryPort {
    private List<JobHistory> jobHistoryList =new ArrayList<>();

    @Override
    public List<JobHistory> getAllJobHistory() {
        return jobHistoryList;
    }

    @Override
    public List<JobHistory> getJobHistoryByState(String state) {
        return jobHistoryList.stream()
                .filter(jobHistory -> jobHistory.getState().equalsIgnoreCase(state))
                .toList();
    }

    @Override
    public List<JobHistory> getJobHistoryByName(String name) {
        return jobHistoryList.stream()
                .filter(jobHistory -> jobHistory.getJobName().equalsIgnoreCase(name))
                .toList();
    }

    @Override
    public List<JobHistory> getLastJobsHistory() {
        return jobHistoryList.stream()
                .sorted((j1, j2) -> j2.getRunnedAt().compareTo(j1.getRunnedAt()))
                .limit(10) // Assuming we want the last 10 jobs
                .toList();
    }

    public List<JobHistory> createAllJobs(List<JobHistory> jobHistories) {
        this.jobHistoryList.addAll(jobHistories);
        return jobHistoryList;
    }
}
