package com.najee.deutsch_job_finder.telegram;

import com.najee.deutsch_job_finder.telegram.dto.TelegramUpdateDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TelegramWebhookController {

    private static final Logger log = LoggerFactory.getLogger(TelegramWebhookController.class);

    private final QuickSearchService quickSearchService;

    public TelegramWebhookController(QuickSearchService quickSearchService) {
        this.quickSearchService = quickSearchService;
    }

    @PostMapping("/webhook/telegram")
    public void handleUpdate(@RequestBody TelegramUpdateDto update) {
        if (update.message() == null || update.message().text() == null) {
            return;
        }

        String text = update.message().text();
        Long chatId = update.message().chat().id();
        String lowerText = text.toLowerCase();

        if (lowerText.startsWith("/search")) {
            quickSearchService.handleSearch(chatId, text);
        } else if (lowerText.startsWith("/details")) {
            quickSearchService.handleDetails(chatId, text);
        } else {
            quickSearchService.handleSearch(chatId, "/search");
        }

        log.info("Handled message from chat {}: {}", chatId, text);
    }
}