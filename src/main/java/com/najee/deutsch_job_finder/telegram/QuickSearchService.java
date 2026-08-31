package com.najee.deutsch_job_finder.telegram;

import com.najee.deutsch_job_finder.ingestion.BundesagenturJobService;
import com.najee.deutsch_job_finder.ingestion.dto.JobSummaryDto;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuickSearchService {

    private final BundesagenturJobService bundesagenturJobService;
    private final TelegramNotificationService notificationService;

    public QuickSearchService(BundesagenturJobService bundesagenturJobService,
                               TelegramNotificationService notificationService) {
        this.bundesagenturJobService = bundesagenturJobService;
        this.notificationService = notificationService;
    }

    public void handleSearch(Long chatId, String text) {
        SearchCommand command = SearchCommand.parse(text);

        if (command == null) {
            notificationService.sendMessage(chatId,
                    "Usage: /search <keywords>, <city>\nExample: /search Java Spring Boot, Berlin");
            return;
        }

        List<JobSummaryDto> results = bundesagenturJobService.searchJobs(
                command.keywords(), command.city(), 25, 1, 5);

        notificationService.sendMessage(chatId, formatResults(command.city(), results));
    }

    private String formatResults(String city, List<JobSummaryDto> results) {
        if (results.isEmpty()) {
            return "No jobs found in " + city + " for that search.";
        }

        StringBuilder sb = new StringBuilder("Found " + results.size() + " jobs in " + city + ":\n\n");
        int i = 1;
        for (JobSummaryDto job : results) {
            sb.append(i++).append(". ").append(job.title())
                    .append(" — ").append(job.company() != null ? job.company() : "Unknown company")
                    .append("\n");
        }
        return sb.toString();
    }
}