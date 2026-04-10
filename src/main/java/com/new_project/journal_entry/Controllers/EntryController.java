package com.new_project.journal_entry.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.new_project.journal_entry.model.WeatherModel;
import com.new_project.journal_entry.services.WeatherService;

@RestController
public class EntryController {

    @Autowired
    WeatherService weatherService;

    @GetMapping("/health")
    public String health() {
        // this is the response
        WeatherModel greeting = weatherService.weatherResponse("India");

        if (greeting != null) {
            return "Hi Kishan, temperature :  " + greeting.getCurrent().getTemperature() + ", feels like"
                    + greeting.getCurrent().getWeatherDescriptions();
        }
        return "OK";
    }
}
