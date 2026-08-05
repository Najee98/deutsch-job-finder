package com.najee.deutsch_job_finder.ingestion.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/*
@JsonIgnoreProperties(ignoreUnknown = true) matters here —
the real response has a big facetten (facets) block we're never going to use.
Without this annotation, Jackson throws on any field you didn't map.
Put it on every DTO in this package.
*/
@JsonIgnoreProperties(ignoreUnknown = true)
public record JobSearchResponseDto(

        @JsonProperty("ergebnisliste") // result list
        List<JobSummaryDto> results,

        @JsonProperty("maxErgebnisse") // max results (total count across all pages)
        int totalResults,

        @JsonProperty("page")
        int page,

        @JsonProperty("size")
        int size

) {}
