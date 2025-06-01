package io.adad.schedulerModule.database;

import io.adad.schedulerModule.domain.DeletedJobDTO;
import io.adad.schedulerModule.domain.JobDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class JobPersistenceAdapterTest {
    @Mock
    private JobMetadataRepository jobMetadataRepository;
    @Mock
    private DeletedJobRepository deletedJobRepository;
    @InjectMocks
    private JobPersistenceAdapter adapter;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSave_NewJob() {
        JobDTO jobDTO = new JobDTO("job1", "0 0 * * *", "http://example.com", 1);
        when(jobMetadataRepository.findByJobName("job1")).thenReturn(Optional.empty());
        adapter.save(jobDTO);
        verify(jobMetadataRepository).save(any(JobMetadata.class));
    }

    @Test
    void testFindByName_Found() {
        JobMetadata metadata = new JobMetadata();
        metadata.setJobName("job1");
        metadata.setCronExpression("0 0 * * *");
        metadata.setUrl("http://example.com");
        metadata.setVersion(1);
        when(jobMetadataRepository.findByJobName("job1")).thenReturn(Optional.of(metadata));
        Optional<JobDTO> result = adapter.findByName("job1");
        assertTrue(result.isPresent());
        assertEquals("job1", result.get().getJobName());
    }

    @Test
    void testFindAll() {
        JobMetadata metadata = new JobMetadata();
        metadata.setJobName("job1");
        metadata.setCronExpression("0 0 * * *");
        metadata.setUrl("http://example.com");
        metadata.setVersion(1);
        when(jobMetadataRepository.findAll()).thenReturn(Arrays.asList(metadata));
        List<JobDTO> result = adapter.findAll();
        assertEquals(1, result.size());
        assertEquals("job1", result.get(0).getJobName());
    }

    @Test
    void testDelete() {
        JobMetadata metadata = new JobMetadata();
        when(jobMetadataRepository.findByJobName("job1")).thenReturn(Optional.of(metadata));
        adapter.delete("job1");
        verify(jobMetadataRepository).delete(metadata);
    }

    @Test
    void testUpdateJob_Found() {
        JobMetadata metadata = new JobMetadata();
        metadata.setJobName("job1");
        metadata.setCronExpression("old");
        metadata.setUrl("old");
        metadata.setVersion(1);
        JobDTO jobDTO = new JobDTO("job1", "new", "new", 1);
        when(jobMetadataRepository.findByJobName("job1")).thenReturn(Optional.of(metadata));
        adapter.updateJob(jobDTO);
        verify(jobMetadataRepository).save(metadata);
        assertEquals("new", metadata.getUrl());
        assertEquals("new", metadata.getCronExpression());
        assertEquals(2, metadata.getVersion());
    }

    @Test
    void testSaveDeletedJob() {
        JobDTO jobDTO = new JobDTO("job1", "0 0 * * *", "http://example.com", 1);
        adapter.saveDeletedJob(jobDTO);
        verify(deletedJobRepository).save(any(DeletedJob.class));
    }

    @Test
    void testFindDeletedJobByJobName_Found() {
        DeletedJob deletedJob = new DeletedJob();
        deletedJob.setJobName("job1");
        deletedJob.setCronExpression("0 0 * * *");
        deletedJob.setUrl("http://example.com");
        deletedJob.setVersion(1);
        deletedJob.setDeletedAt(ZonedDateTime.now());
        when(deletedJobRepository.findDeletedJobByJobName("job1")).thenReturn(Optional.of(deletedJob));
        Optional<JobDTO> result = adapter.findDeletedJobByJobName("job1");
        assertTrue(result.isPresent());
        assertEquals("job1", result.get().getJobName());
    }

    @Test
    void testDeleteDeletedJob() {
        DeletedJob deletedJob = new DeletedJob();
        when(deletedJobRepository.findDeletedJobByJobName("job1")).thenReturn(Optional.of(deletedJob));
        adapter.deleteDeletedJob("job1");
        verify(deletedJobRepository).delete(deletedJob);
    }

    @Test
    void testGetAllDeletedJobs() {
        DeletedJob deletedJob = new DeletedJob();
        deletedJob.setJobName("job1");
        deletedJob.setCronExpression("0 0 * * *");
        deletedJob.setUrl("http://example.com");
        deletedJob.setVersion(1);
        deletedJob.setDeletedAt(ZonedDateTime.now());
        when(deletedJobRepository.findAll()).thenReturn(Arrays.asList(deletedJob));
        List<DeletedJobDTO> result = adapter.getAllDeletedJobs();
        assertEquals(1, result.size());
        assertEquals("job1", result.get(0).getJobName());
    }

    @Test
    void testFindDeletedJobByName_Found() {
        DeletedJob deletedJob = new DeletedJob();
        deletedJob.setJobName("job1");
        deletedJob.setCronExpression("0 0 * * *");
        deletedJob.setUrl("http://example.com");
        deletedJob.setVersion(1);
        deletedJob.setDeletedAt(ZonedDateTime.now());
        when(deletedJobRepository.findDeletedJobByJobName("job1")).thenReturn(Optional.of(deletedJob));
        Optional<DeletedJobDTO> result = adapter.findDeletedJobByName("job1");
        assertTrue(result.isPresent());
        assertEquals("job1", result.get().getJobName());
    }

    @Test
    void testGetTotalJobCount() {
        when(jobMetadataRepository.count()).thenReturn(10L);
        long count = adapter.getTotalJobCount();
        assertEquals(10L, count);
    }
} 