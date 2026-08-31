package com.najee.deutsch_job_finder.telegram;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class TelegramNotificationService {

    private final RestClient telegramClient;

    public TelegramNotificationService(RestClient telegramClient) {
        this.telegramClient = telegramClient;
    }

    public void sendMessage(Long chatId, String text) {
        telegramClient.post()
                .uri("/sendMessage")
                .body(Map.of(
                        "chat_id", chatId,
                        "text", text,
                        "parse_mode", "Markdown"
                ))
                .retrieve()
                .toBodilessEntity();
    }
}