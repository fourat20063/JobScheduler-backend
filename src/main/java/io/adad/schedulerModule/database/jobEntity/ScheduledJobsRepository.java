package io.adad.schedulerModule.database.jobEntity;

import io.adad.schedulerModule.database.JobMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ScheduledJobsRepository extends JpaRepository<JobMetadata, String> {
    Optional<JobMetadata> findByJobName(String jobName);
}
