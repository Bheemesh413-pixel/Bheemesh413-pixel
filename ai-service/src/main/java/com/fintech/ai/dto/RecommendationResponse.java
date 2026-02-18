package com.fintech.ai.dto;

import java.util.List;

public class RecommendationResponse {

    private List<String> recommendations;
    private String summary;

    public RecommendationResponse(List<String> recommendations, String summary) {
        this.recommendations = recommendations;
        this.summary = summary;
    }

    public List<String> getRecommendations() { return recommendations; }
    public void setRecommendations(List<String> recommendations) { this.recommendations = recommendations; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
}
