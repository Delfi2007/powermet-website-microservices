package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ConsumerDashboardResponse {
    private String consumerId;
    private String consumerName;
    private Double currentUsage;
    private Double totalUsage;
    private Double estimatedBill;
    private String status;
    private LocalDateTime lastUpdated;
    private List<String> alerts;

    // Default constructor
    public ConsumerDashboardResponse() {}

    // Constructor
    public ConsumerDashboardResponse(String consumerId, String consumerName, Double currentUsage, 
                                   Double totalUsage, Double estimatedBill, String status, 
                                   LocalDateTime lastUpdated, List<String> alerts) {
        this.consumerId = consumerId;
        this.consumerName = consumerName;
        this.currentUsage = currentUsage;
        this.totalUsage = totalUsage;
        this.estimatedBill = estimatedBill;
        this.status = status;
        this.lastUpdated = lastUpdated;
        this.alerts = alerts;
    }

    // Getters and setters
    public String getConsumerId() { return consumerId; }
    public void setConsumerId(String consumerId) { this.consumerId = consumerId; }

    public String getConsumerName() { return consumerName; }
    public void setConsumerName(String consumerName) { this.consumerName = consumerName; }

    public Double getCurrentUsage() { return currentUsage; }
    public void setCurrentUsage(Double currentUsage) { this.currentUsage = currentUsage; }

    public Double getTotalUsage() { return totalUsage; }
    public void setTotalUsage(Double totalUsage) { this.totalUsage = totalUsage; }

    public Double getEstimatedBill() { return estimatedBill; }
    public void setEstimatedBill(Double estimatedBill) { this.estimatedBill = estimatedBill; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }

    public List<String> getAlerts() { return alerts; }
    public void setAlerts(List<String> alerts) { this.alerts = alerts; }
}