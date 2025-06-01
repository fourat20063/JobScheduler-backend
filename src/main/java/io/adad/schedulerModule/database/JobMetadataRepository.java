package io.adad.schedulerModule.database;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JobMetadataRepository extends JpaRepository<JobMetadata, String> {
    Optional<JobMetadata> findByJobName(String jobName);
}