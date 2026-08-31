package com.najee.deutsch_job_finder.telegtam;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TelegramWebhookController {

    private static final Logger log = LoggerFactory.getLogger(TelegramWebhookController.class);

    @PostMapping("/webhook/telegram")
    public void handleUpdate(@RequestBody Map<String, Object> update) {
        log.info("Received Telegram update: {}", update);
    }
}