package io.adad.schedulerModule.adapter.scheduler.quartz;

import io.adad.schedulerModule.database.JobHistoryEntity;
import io.adad.schedulerModule.database.JobHistoryRepository;
import io.adad.schedulerModule.database.JobMetadataRepository;
import io.adad.schedulerModule.database.JobMetadata;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.web.client.RestTemplate;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.ZonedDateTime;

public class HttpJobAdapter implements Job {
    private final JobMetadataRepository jobMetadataRepository;
    private final JobHistoryRepository jobHistoryRepository;
    private final RestTemplate restTemplate;

    public HttpJobAdapter(JobMetadataRepository jobMetadataRepository, 
                         JobHistoryRepository jobHistoryRepository,
                         RestTemplate restTemplate) {
        this.jobMetadataRepository = jobMetadataRepository;
        this.jobHistoryRepository = jobHistoryRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        String jobName = context.getJobDetail().getKey().getName();
        JobHistoryEntity history = new JobHistoryEntity();
        history.setJobName(jobName);
        history.setRunnedAt(ZonedDateTime.now());
        
        // Determine if this is a manual trigger
        boolean isManualTrigger = context.getMergedJobDataMap().getBoolean("manualTrigger");
        history.setTriggerType(isManualTrigger ? "MANUAL" : "AUTOMATIC");
        
        JobMetadata jobMetadata = jobMetadataRepository.findByJobName(jobName)
            .orElseThrow(() -> new JobExecutionException("No metadata found for job: " + jobName));

        try {
            restTemplate.postForEntity(jobMetadata.getUrl(), null, String.class);
            System.out.println("Triggered: " + jobMetadata.getUrl());
            
            history.setState("SUCCEEDED");
        } catch (Exception e) {
            history.setState("FAILED");
            history.setExceptionMessage(e.getMessage());
            
            // Get full stack trace
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            e.printStackTrace(pw);
            history.setStackTrace(sw.toString());
            
            throw new JobExecutionException("Failed to call " + jobMetadata.getUrl(), e);
        } finally {
            jobHistoryRepository.save(history);
        }
    }
}