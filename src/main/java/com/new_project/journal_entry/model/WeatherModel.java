package com.new_project.journal_entry.model;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WeatherModel {
    private Current current;

    @Getter
    @Setter
    public class Current {
        @JsonProperty("observation_time")
        public String observationTime;
        public int temperature;

        @JsonProperty("weather_descriptions")
        public ArrayList<String> weatherDescriptions;

        public int humidity;
        public int feelslike;

        public int visibility;
    }

}
