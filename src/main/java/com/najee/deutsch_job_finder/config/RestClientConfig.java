package com.najee.deutsch_job_finder.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    RestClient bundesagenturClient() {
        return RestClient.builder()
                .baseUrl("https://rest.arbeitsagentur.de/jobboerse/jobsuche-service")
                .defaultHeader("X-API-Key", "jobboerse-jobsuche")
                .build();
    }
}
