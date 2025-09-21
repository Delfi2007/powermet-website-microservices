package com.powermet.analytics.dto;

import java.time.LocalDateTime;

public class EnergyForecastResponse {
    private String meterId;
    private Double forecastedUsage;
    private String period;
    private Double confidence;
    private LocalDateTime timestamp;

    public EnergyForecastResponse() {}

    public String getMeterId() { return meterId; }
    public void setMeterId(String meterId) { this.meterId = meterId; }
    public Double getForecastedUsage() { return forecastedUsage; }
    public void setForecastedUsage(Double forecastedUsage) { this.forecastedUsage = forecastedUsage; }
    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }
    public Double getConfidence() { return confidence; }
    public void setConfidence(Double confidence) { this.confidence = confidence; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}