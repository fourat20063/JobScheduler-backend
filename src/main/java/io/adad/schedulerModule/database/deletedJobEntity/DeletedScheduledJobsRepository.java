package io.adad.schedulerModule.database.deletedJobEntity;

import io.adad.schedulerModule.database.DeletedJob;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DeletedScheduledJobsRepository extends JpaRepository<DeletedJob, String> {
    Optional<DeletedJob> findDeletedJobByJobName(String jobName);


}
