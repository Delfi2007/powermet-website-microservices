package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.List;

public class DemandForecastResponse {
    private List<ForecastPoint> hourlyForecast;
    private double peakPrediction;
    private LocalDateTime peakTime;
    private double confidenceLevel;
    private String modelUsed;
    private String region;
    private Double forecastedDemand;
    private String period;
    private Double confidence;
    private LocalDateTime timestamp;
    private Integer forecastDays;
    
    public DemandForecastResponse() {}
    
    public DemandForecastResponse(List<ForecastPoint> hourlyForecast, double peakPrediction,
                                 LocalDateTime peakTime, double confidenceLevel, String modelUsed) {
        this.hourlyForecast = hourlyForecast;
        this.peakPrediction = peakPrediction;
        this.peakTime = peakTime;
        this.confidenceLevel = confidenceLevel;
        this.modelUsed = modelUsed;
    }
    
    public List<ForecastPoint> getHourlyForecast() {
        return hourlyForecast;
    }
    
    public void setHourlyForecast(List<ForecastPoint> hourlyForecast) {
        this.hourlyForecast = hourlyForecast;
    }
    
    public double getPeakPrediction() {
        return peakPrediction;
    }
    
    public void setPeakPrediction(double peakPrediction) {
        this.peakPrediction = peakPrediction;
    }
    
    public LocalDateTime getPeakTime() {
        return peakTime;
    }
    
    public void setPeakTime(LocalDateTime peakTime) {
        this.peakTime = peakTime;
    }
    
    public double getConfidenceLevel() {
        return confidenceLevel;
    }
    
    public void setConfidenceLevel(double confidenceLevel) {
        this.confidenceLevel = confidenceLevel;
    }
    
    public String getModelUsed() {
        return modelUsed;
    }
    
    public void setModelUsed(String modelUsed) {
        this.modelUsed = modelUsed;
    }
    
    // Additional setters needed by service
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public Double getForecastedDemand() { return forecastedDemand; }
    public void setForecastedDemand(Double forecastedDemand) { this.forecastedDemand = forecastedDemand; }
    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }
    public Double getConfidence() { return confidence; }
    public void setConfidence(Double confidence) { this.confidence = confidence; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public Integer getForecastDays() { return forecastDays; }
    public void setForecastDays(Integer forecastDays) { this.forecastDays = forecastDays; }
    
    public static class ForecastPoint {
        private LocalDateTime timestamp;
        private double predictedDemand;
        private double confidence;
        
        public ForecastPoint() {}
        
        public ForecastPoint(LocalDateTime timestamp, double predictedDemand, double confidence) {
            this.timestamp = timestamp;
            this.predictedDemand = predictedDemand;
            this.confidence = confidence;
        }
        
        public LocalDateTime getTimestamp() {
            return timestamp;
        }
        
        public void setTimestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
        }
        
        public double getPredictedDemand() {
            return predictedDemand;
        }
        
        public void setPredictedDemand(double predictedDemand) {
            this.predictedDemand = predictedDemand;
        }
        
        public double getConfidence() {
            return confidence;
        }
        
        public void setConfidence(double confidence) {
            this.confidence = confidence;
        }
    }
}