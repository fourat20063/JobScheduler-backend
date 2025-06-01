package io.adad.schedulerModule.database;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DeletedJobRepository extends JpaRepository<DeletedJob, String> {
    Optional<DeletedJob> findDeletedJobByJobName(String jobName);
}
