package io.adad.schedulerModule.database;

import io.adad.schedulerModule.database.JobHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobHistoryRepository extends JpaRepository<JobHistoryEntity, String> {
    List<JobHistoryEntity> findByJobName(String jobName);
    List<JobHistoryEntity> findByState(String state);
} 