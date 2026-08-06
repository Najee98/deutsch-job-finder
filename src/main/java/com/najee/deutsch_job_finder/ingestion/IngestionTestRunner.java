//package com.najee.deutsch_job_finder.ingestion;
//
//import com.najee.deutsch_job_finder.entities.Job;
//import com.najee.deutsch_job_finder.ingestion.BundesagenturJobService;
//import com.najee.deutsch_job_finder.ingestion.dto.JobSummaryDto;
//import com.najee.deutsch_job_finder.ingestion.dto.LocationDto;
//import com.najee.deutsch_job_finder.repositories.JobRepository;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Component
//public class IngestionTestRunner implements CommandLineRunner {
//
//    private static final Logger log = LoggerFactory.getLogger(IngestionTestRunner.class);
//
//    private final BundesagenturJobService bundesagenturJobService;
//    private final JobRepository jobRepository;
//
//    public IngestionTestRunner(BundesagenturJobService bundesagenturJobService, JobRepository jobRepository) {
//        this.bundesagenturJobService = bundesagenturJobService;
//        this.jobRepository = jobRepository;
//    }
//
//    @Override
//    public void run(String... args) {
//        List<BundesagenturJobService.JobWithDescription> jobs = bundesagenturJobService.fetchJobsWithDescriptions(
//                "Java Spring Boot", "Berlin", 25);
//
//        int saved = 0;
//        int skipped = 0;
//
//        for (BundesagenturJobService.JobWithDescription jwd : jobs) {
//            JobSummaryDto summary = jwd.summary();
//
//            if (jobRepository.existsByRefNumber(summary.refNumber())) {
//                skipped++;
//                continue;
//            }
//
//            LocationDto location = summary.primaryLocation();
//
//            Job job = new Job(
//                    summary.refNumber(),
//                    summary.title(),
//                    summary.company(),
//                    location != null ? location.address().city() : null,
//                    location != null ? location.address().postalCode() : null,
//                    location != null ? location.address().region() : null,
//                    location != null ? location.latitude() : null,
//                    location != null ? location.longitude() : null,
//                    summary.mainProfession(),
//                    summary.relatedProfessions() != null
//                            ? summary.relatedProfessions().toArray(new String[0])
//                            : null,
//                    summary.remotePossible(),
//                    summary.fullTime(),
//                    summary.salaryFrom(),
//                    summary.salaryTo(),
//                    summary.firstPublished(),
//                    jwd.description()
//            );
//
//            jobRepository.save(job);
//            saved++;
//        }
//
//        log.info("Ingestion test run complete — saved: {}, skipped (already existed): {}", saved, skipped);
//    }
//}