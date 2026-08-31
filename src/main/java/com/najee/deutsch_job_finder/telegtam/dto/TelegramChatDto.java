package com.najee.deutsch_job_finder.telegtam.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TelegramChatDto(
        @JsonProperty("id") Long id,
        @JsonProperty("type") String type
) {}