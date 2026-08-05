package com.najee.deutsch_job_finder.ingestion.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record JobDetailDto(

        @JsonProperty("referenznummer") // reference number — join key back to the summary
        String refNumber,

        @JsonProperty("stellenangebotsBeschreibung") // job posting description — full text, embedding input
        String description

) {}
