package com.najee.deutsch_job_finder.ingestion.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record JobSummaryDto(

        @JsonProperty("referenznummer") // reference number — natural dedup key
        String refNumber,

        @JsonProperty("stellenangebotsTitel") // job posting title
        String title,

        @JsonProperty("firma") // company
        String company,

        @JsonProperty("stellenlokationen") // job locations — already filtered to the searched city
        List<LocationDto> locations,

        @JsonProperty("hauptberuf") // main profession
        String mainProfession,

        @JsonProperty("alleBerufe") // all professions (related job titles)
        List<String> relatedProfessions,

        @JsonProperty("homeofficemoeglich") // home office possible
        Boolean remotePossible,

        @JsonProperty("arbeitszeitVollzeit") // working time full-time
        Boolean fullTime,

        /*
        salaryFrom/salaryTo as BigDecimal, not int or double —
        money fields should never be primitive floating point,
        and Jackson deserializes cleanly into BigDecimal from either
        the plain int (40000) or decimal (79000.0) forms we saw in the real payload.
        Both fields also need to tolerate null,
        since most postings had verguetungsangabe: KEINE_ANGABEN (no information)
        and omitted salary entirely.
        */
        @JsonProperty("gehaltsspanneVon") // salary range from
        BigDecimal salaryFrom,

        @JsonProperty("gehaltsspanneBis") // salary range to
        BigDecimal salaryTo,

        @JsonProperty("datumErsteVeroeffentlichung") // date of first publication
        LocalDate firstPublished

) {
    // convenience accessor — search API returns one matched location per result
    public LocationDto primaryLocation() {
        return (locations == null || locations.isEmpty()) ? null : locations.get(0);
    }
}
