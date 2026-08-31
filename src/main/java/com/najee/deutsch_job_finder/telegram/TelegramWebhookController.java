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
            return; // non-text update (sticker, edited message, etc.) — ignore for now
        }

        String text = update.message().text();
        Long chatId = update.message().chat().id();

        if (text.toLowerCase().startsWith("/search")) {
            quickSearchService.handleSearch(chatId, text);
        } else {
            quickSearchService.handleSearch(chatId, "/search"); // triggers usage message
        }

        log.info("Handled message from chat {}: {}", chatId, text);
    }
}