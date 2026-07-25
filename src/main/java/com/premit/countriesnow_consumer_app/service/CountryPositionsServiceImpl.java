package com.premit.countriesnow_consumer_app.service;

import com.premit.countriesnow_consumer_app.dto.CountryPositionsDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class CountryPositionsServiceImpl implements CountryPositionsService {

    @Override
    public CountryPositionsDTO getCountryPositions() {
        String url = "https://countriesnow.space/api/v0.1/countries/positions";
        RestTemplate restTemplate = new RestTemplate();
        CountryPositionsDTO response = restTemplate.getForEntity(url, CountryPositionsDTO.class).getBody();
        return response;
    }
}
