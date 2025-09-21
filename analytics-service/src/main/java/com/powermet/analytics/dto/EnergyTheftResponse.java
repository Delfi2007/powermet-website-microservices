package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class EnergyTheftResponse {
    private String region;
    private List<Map<String, Object>> suspiciousMeters;
    private Map<String, Object> theftStatistics;
    private Double estimatedLoss;
    private Integer totalIncidents;
    private LocalDateTime timestamp;
    private Double theftPercentage;

    public EnergyTheftResponse() {}

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public List<Map<String, Object>> getSuspiciousMeters() { return suspiciousMeters; }
    public void setSuspiciousMeters(List<Map<String, Object>> suspiciousMeters) { this.suspiciousMeters = suspiciousMeters; }
    public void setSuspiciousMeterIds(List<String> meterIds) { 
        this.suspiciousMeters = meterIds.stream()
            .map(id -> Map.<String, Object>of("meterId", id, "status", "SUSPICIOUS"))
            .collect(java.util.stream.Collectors.toList());
    }
    public Map<String, Object> getTheftStatistics() { return theftStatistics; }
    public void setTheftStatistics(Map<String, Object> theftStatistics) { this.theftStatistics = theftStatistics; }
    public Double getEstimatedLoss() { return estimatedLoss; }
    public void setEstimatedLoss(Double estimatedLoss) { this.estimatedLoss = estimatedLoss; }
    public Integer getTotalIncidents() { return totalIncidents; }
    public void setTotalIncidents(Integer totalIncidents) { this.totalIncidents = totalIncidents; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    // Additional getters/setters needed by service
    public Double getTheftPercentage() { return theftPercentage; }
    public void setTheftPercentage(Double theftPercentage) { this.theftPercentage = theftPercentage; }
}