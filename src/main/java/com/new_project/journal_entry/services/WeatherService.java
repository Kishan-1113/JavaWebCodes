package com.new_project.journal_entry.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.new_project.journal_entry.model.WeatherModel;

@Component
public class WeatherService {

    private static final String apiKey = "5a6c58ee32cffe538f8cc829a9bd4d31";

    // concatenate the querry here after querry
    private static final String API = "http://api.weatherstack.com/current?access_key=" + apiKey + "&query=";

    @Autowired
    private RestTemplate restTemplate;

    public WeatherModel weatherResponse(String region) {
        String finalApi = API + region.trim();
        // RequestEntity means is there any headers going with the request ?
        // in our case it is null because we are not sending any headers
        ResponseEntity<WeatherModel> response = restTemplate.exchange(finalApi, HttpMethod.GET, null,
                WeatherModel.class);
        return response.getBody();
    }

}
