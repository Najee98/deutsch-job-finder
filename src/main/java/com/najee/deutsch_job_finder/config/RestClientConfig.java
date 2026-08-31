package com.najee.deutsch_job_finder.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${telegram.bot.token}")
    private String telegramBotToken;

    @Bean
    RestClient telegramClient() {
        return RestClient.builder()
                .baseUrl("https://api.telegram.org/bot" + telegramBotToken)
                .build();
    }

    @Bean
    RestClient bundesagenturClient() {
        return RestClient.builder()
                .baseUrl("https://rest.arbeitsagentur.de/jobboerse/jobsuche-service")
                .defaultHeader("X-API-Key", "jobboerse-jobsuche")
                .build();
    }
}
