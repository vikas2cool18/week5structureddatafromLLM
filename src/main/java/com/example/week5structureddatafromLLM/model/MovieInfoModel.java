package com.example.week5structureddatafromLLM.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public class MovieInfoModel {

    public record MovieInfo(
            @JsonPropertyDescription("The title of the movie") String title,
            @JsonPropertyDescription("The director of the movie") String director,
            @JsonPropertyDescription("The year the movie was released") int year,
            @JsonPropertyDescription("The actors in the movie") List<String> actors) {

    }

}
