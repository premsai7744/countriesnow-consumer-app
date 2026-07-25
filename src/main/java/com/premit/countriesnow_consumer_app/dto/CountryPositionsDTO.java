package com.premit.countriesnow_consumer_app.dto;

import lombok.Data;

import java.util.List;

@Data
public class CountryPositionsDTO {
    private boolean error;
    private String msg;
    private List<CountryDTO> data;
}
