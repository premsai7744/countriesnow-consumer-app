package com.premit.countriesnow_consumer_app.controller;

import com.premit.countriesnow_consumer_app.dto.CountryPositionsDTO;
import com.premit.countriesnow_consumer_app.service.CountryPositionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CountryPositionsController {

    @Autowired
    CountryPositionsService countryPositionsService;

    @GetMapping("/get/positions")
    public CountryPositionsDTO getCountryPositions(){
        CountryPositionsDTO response = countryPositionsService.getCountryPositions();
        return response;
    }
}
