package com.fintech.ai.dto;

public class FraudDetectionResponse {

    private boolean fraudulent;
    private double riskScore;
    private String analysis;
    private String recommendation;

    public FraudDetectionResponse(boolean fraudulent, double riskScore, String analysis, String recommendation) {
        this.fraudulent = fraudulent;
        this.riskScore = riskScore;
        this.analysis = analysis;
        this.recommendation = recommendation;
    }

    public boolean isFraudulent() { return fraudulent; }
    public void setFraudulent(boolean fraudulent) { this.fraudulent = fraudulent; }
    public double getRiskScore() { return riskScore; }
    public void setRiskScore(double riskScore) { this.riskScore = riskScore; }
    public String getAnalysis() { return analysis; }
    public void setAnalysis(String analysis) { this.analysis = analysis; }
    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }
}
