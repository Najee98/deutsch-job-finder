package com.najee.deutsch_job_finder.ingestion;


import com.najee.deutsch_job_finder.ingestion.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

@Service
public class BundesagenturJobService {

    private static final Logger log = LoggerFactory.getLogger(BundesagenturJobService.class);

    private final RestClient bundesagenturClient;

    public BundesagenturJobService(RestClient bundesagenturClient) {
        this.bundesagenturClient = bundesagenturClient;
    }

    /**
     * Searches jobs for one city. was = skills/keywords, wo = city.
     */
    public List<JobSummaryDto> searchJobs(String was, String wo, int umkreisKm, int page, int size) {
        JobSearchResponseDto response = bundesagenturClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/pc/v6/jobs")
                        .queryParam("was", was)
                        .queryParam("wo", wo)
                        .queryParam("umkreis", umkreisKm)
                        .queryParam("page", page)
                        .queryParam("size", size)
                        .build())
                .retrieve()
                .body(JobSearchResponseDto.class);

        return response != null && response.results() != null
                ? response.results()
                : List.of();
    }

    /**
     * Fetches full description for one job by its refnr.
     * Returns null if the detail call fails (e.g. posting expired/removed) —
     * caller decides whether to skip or persist without description.
     */
    public JobDetailDto getJobDetails(String refNumber) {
        String encodedRefNumber = Base64.getEncoder()
                .encodeToString(refNumber.getBytes(StandardCharsets.UTF_8));

        try {
            return bundesagenturClient.get()
                    .uri("/pc/v4/jobdetails/{refnr}", encodedRefNumber)
                    .retrieve()
                    .body(JobDetailDto.class);
        } catch (RestClientResponseException ex) {
            log.warn("Failed to fetch details for refnr {}: {} {}",
                    refNumber, ex.getStatusCode(), ex.getMessage());
            return null;
        }
    }

    /**
     * Orchestration: search + fetch details for every result, combined into
     * one record per job ready for entity mapping.
     */
    public List<JobWithDescription> fetchJobsWithDescriptions(String was, String wo, int umkreisKm) {
        List<JobSummaryDto> summaries = searchJobs(was, wo, umkreisKm, 1, 25);

        return summaries.stream()
                .map(summary -> {
                    JobDetailDto detail = getJobDetails(summary.refNumber());
                    String description = detail != null ? detail.description() : null;
                    return new JobWithDescription(summary, description);
                })
                .toList();
    }

    public record JobWithDescription(JobSummaryDto summary, String description) {}
}
