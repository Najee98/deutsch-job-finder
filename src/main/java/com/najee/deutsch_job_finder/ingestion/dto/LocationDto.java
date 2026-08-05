package com.najee.deutsch_job_finder.ingestion.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LocationDto(

        @JsonProperty("adresse") // address
        AddressDto address,

        @JsonProperty("breite") // latitude (lit. "width")
        Double latitude,

        @JsonProperty("laenge") // longitude (lit. "length")
        Double longitude

) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record AddressDto(
            @JsonProperty("ort") // city/place
            String city,

            @JsonProperty("plz") // postal code
            String postalCode,

            @JsonProperty("region")
            String region,

            @JsonProperty("land") // country
            String country
    ) {}
}
