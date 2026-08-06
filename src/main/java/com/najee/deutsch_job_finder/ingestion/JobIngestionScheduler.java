package com.najee.deutsch_job_finder.ingestion;

import com.najee.deutsch_job_finder.entities.Job;
import com.najee.deutsch_job_finder.ingestion.BundesagenturJobService.JobWithDescription;
import com.najee.deutsch_job_finder.ingestion.dto.JobSummaryDto;
import com.najee.deutsch_job_finder.ingestion.dto.LocationDto;
import com.najee.deutsch_job_finder.repositories.JobRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JobIngestionScheduler {

    private static final Logger log = LoggerFactory.getLogger(JobIngestionScheduler.class);

    private final BundesagenturJobService bundesagenturJobService;
    private final JobRepository jobRepository;

    public JobIngestionScheduler(BundesagenturJobService bundesagenturJobService, JobRepository jobRepository) {
        this.bundesagenturJobService = bundesagenturJobService;
        this.jobRepository = jobRepository;
    }

    @Scheduled(fixedRate = 6, timeUnit = java.util.concurrent.TimeUnit.HOURS)
    public void ingestJobs() {
        // Hardcoded search for now — becomes dynamic per-user-search in step 3.
        List<JobWithDescription> jobs = bundesagenturJobService.fetchJobsWithDescriptions(
                "Java Spring Boot", "Berlin", 25);

        int saved = 0;
        int skipped = 0;

        for (JobWithDescription jwd : jobs) {
            JobSummaryDto summary = jwd.summary();

            if (jobRepository.existsByRefNumber(summary.refNumber())) {
                skipped++;
                continue;
            }

            LocationDto location = summary.primaryLocation();

            Job job = new Job(
                    summary.refNumber(),
                    summary.title(),
                    summary.company(),
                    location != null ? location.address().city() : null,
                    location != null ? location.address().postalCode() : null,
                    location != null ? location.address().region() : null,
                    location != null ? location.latitude() : null,
                    location != null ? location.longitude() : null,
                    summary.mainProfession(),
                    summary.relatedProfessions() != null
                            ? summary.relatedProfessions().toArray(new String[0])
                            : null,
                    summary.remotePossible(),
                    summary.fullTime(),
                    summary.salaryFrom(),
                    summary.salaryTo(),
                    summary.firstPublished(),
                    jwd.description()
            );

            jobRepository.save(job);
            saved++;
        }

        log.info("Scheduled ingestion run complete — saved: {}, skipped (already existed): {}", saved, skipped);
    }
}