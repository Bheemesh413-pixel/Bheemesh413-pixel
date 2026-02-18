package com.fintech.ai.dto;

import jakarta.validation.constraints.NotNull;

public class RecommendationRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    private String category;
    private String preferences;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getPreferences() { return preferences; }
    public void setPreferences(String preferences) { this.preferences = preferences; }
}
