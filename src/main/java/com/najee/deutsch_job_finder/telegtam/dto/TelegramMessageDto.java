package com.najee.deutsch_job_finder.telegtam.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TelegramMessageDto(
        @JsonProperty("message_id") Long messageId,
        @JsonProperty("from") TelegramUserDto from,
        @JsonProperty("chat") TelegramChatDto chat,
        @JsonProperty("text") String text
) {}