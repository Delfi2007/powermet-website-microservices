package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ConsumptionComparisonResponse {
    private String consumerId;
    private Double currentUsage;
    private Double averageUsage;
    private Double percentageDifference;
    private List<String> comparisons;
    private LocalDateTime timestamp;

    public ConsumptionComparisonResponse() {}

    // Getters and setters
    public String getConsumerId() { return consumerId; }
    public void setConsumerId(String consumerId) { this.consumerId = consumerId; }
    public Double getCurrentUsage() { return currentUsage; }
    public void setCurrentUsage(Double currentUsage) { this.currentUsage = currentUsage; }
    public Double getAverageUsage() { return averageUsage; }
    public void setAverageUsage(Double averageUsage) { this.averageUsage = averageUsage; }
    public Double getPercentageDifference() { return percentageDifference; }
    public void setPercentageDifference(Double percentageDifference) { this.percentageDifference = percentageDifference; }
    public List<String> getComparisons() { return comparisons; }
    public void setComparisons(List<String> comparisons) { this.comparisons = comparisons; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}