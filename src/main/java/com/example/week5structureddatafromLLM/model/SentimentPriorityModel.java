package com.example.week5structureddatafromLLM.model;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public class SentimentPriorityModel {

    public enum Sentiment {
        POSITIVE, NEUTRAL, NEGATIVE
    }

    public record FeedbackAnalysis(
            @JsonPropertyDescription("The sentiment of the feedback: POSITIVE, NEUTRAL, or NEGATIVE") Sentiment sentiment,
            @JsonPropertyDescription("Whether the feedback requires urgent attention") boolean isUrgent) {
    }

}
