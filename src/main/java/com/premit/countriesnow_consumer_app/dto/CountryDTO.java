package com.premit.countriesnow_consumer_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CountryDTO {

    private String name;

    private String iso2;

    @JsonProperty(value="long")
    private int longitude;

    private int lat;

}
