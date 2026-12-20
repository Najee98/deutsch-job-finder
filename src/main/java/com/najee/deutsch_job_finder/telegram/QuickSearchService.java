package com.najee.deutsch_job_finder.telegram;

import com.najee.deutsch_job_finder.ingestion.BundesagenturJobService;
import com.najee.deutsch_job_finder.ingestion.dto.JobDetailDto;
import com.najee.deutsch_job_finder.ingestion.dto.JobSummaryDto;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class QuickSearchService {

    private final BundesagenturJobService bundesagenturJobService;
    private final TelegramNotificationService notificationService;

    // In-memory only — quick search is deliberately stateless/no-DB per the ad-hoc design.
    // Lost on restart, which is fine: it's just "what did this chat last search."
    private final Map<Long, List<JobSummaryDto>> lastResultsByChat = new ConcurrentHashMap<>();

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

        lastResultsByChat.put(chatId, results);
        notificationService.sendMessage(chatId, formatResults(command.city(), results));
    }

    public void handleDetails(Long chatId, String text) {
        List<JobSummaryDto> lastResults = lastResultsByChat.get(chatId);

        if (lastResults == null || lastResults.isEmpty()) {
            notificationService.sendMessage(chatId, "Run /search first, then /details <number>.");
            return;
        }

        int index = parseIndex(text);
        if (index < 1 || index > lastResults.size()) {
            notificationService.sendMessage(chatId,
                    "Pick a number between 1 and " + lastResults.size() + " from your last search.");
            return;
        }

        JobSummaryDto job = lastResults.get(index - 1);
        JobDetailDto detail = bundesagenturJobService.getJobDetails(job.refNumber());

        String description = (detail != null && detail.description() != null)
                ? detail.description()
                : "Details unavailable for this listing right now.";

        // Telegram's hard message-length cap is 4096 chars — truncate defensively.
        if (description.length() > 3800) {
            description = description.substring(0, 3800) + "...\n\n[truncated]";
        }

        String reply = job.title() + " — " + (job.company() != null ? job.company() : "Unknown company")
                + "\n\n" + description;

        notificationService.sendMessage(chatId, reply);
    }

    private int parseIndex(String text) {
        try {
            String digits = text.replaceFirst("(?i)^/details\\s*", "").trim();
            return Integer.parseInt(digits);
        } catch (NumberFormatException e) {
            return -1;
        }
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
        sb.append("\nSend /details <number> to see the full listing.");
        return sb.toString();
    }
}