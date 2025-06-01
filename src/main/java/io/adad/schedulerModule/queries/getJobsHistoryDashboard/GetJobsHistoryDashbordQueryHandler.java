package io.adad.schedulerModule.queries.getJobsHistoryDashboard;

import io.adad.schedulerModule.domain.HistoryStatsDTO;
import io.adad.schedulerModule.domain.JobHistory;
import io.adad.schedulerModule.ports.JobSchedulerHistoryPort;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class GetJobsHistoryDashbordQueryHandler {

    private final JobSchedulerHistoryPort jobSchedulerHistoryPort;

    public GetJobsHistoryDashbordQueryHandler(JobSchedulerHistoryPort jobSchedulerHistoryPort) {
        this.jobSchedulerHistoryPort = jobSchedulerHistoryPort;
    }

    public HistoryStatsDTO handle(GetJobsHistoryDashbordQuery query) {
        List<JobHistory> allHistory = jobSchedulerHistoryPort.getAllJobHistory();
        HistoryStatsDTO stats = new HistoryStatsDTO();

        LocalDate today = LocalDate.now();

        for (int i = 7; i >= 1; i--) {
            LocalDate day = today.minusDays(7 - i);
            int failed = 0;
            int succ = 0;

            for (JobHistory h : allHistory) {
                LocalDate runDate = h.getRunnedAt().toLocalDate(); // adjust if runnedAt is not LocalDateTime
                if (runDate.equals(day)) {
                    if ("FAILED".equals(h.getState())) failed++;
                    if ("SUCCEEDED".equals(h.getState())) succ++;
                }
            }

            // Use reflection or switch to set the correct field
            switch (i) {
                case 7: stats.setDayNum7Failed(failed); stats.setDayNum7Succ(succ); break;
                case 6: stats.setDayNum6Failed(failed); stats.setDayNum6Succ(succ); break;
                case 5: stats.setDayNum5Failed(failed); stats.setDayNum5Succ(succ); break;
                case 4: stats.setDayNum4Failed(failed); stats.setDayNum4Succ(succ); break;
                case 3: stats.setDayNum3Failed(failed); stats.setDayNum3Succ(succ); break;
                case 2: stats.setDayNum2Failed(failed); stats.setDayNum2Succ(succ); break;
                case 1: stats.setDayNum1Failed(failed); stats.setDayNum1Succ(succ); break;
            }
        }

        return stats;
    }


}
