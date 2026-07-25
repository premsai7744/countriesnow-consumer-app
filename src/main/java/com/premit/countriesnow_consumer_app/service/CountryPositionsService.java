package com.premit.countriesnow_consumer_app.service;

import com.premit.countriesnow_consumer_app.dto.CountryPositionsDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CountryPositionsService {

    CountryPositionsDTO getCountryPositions();
}
