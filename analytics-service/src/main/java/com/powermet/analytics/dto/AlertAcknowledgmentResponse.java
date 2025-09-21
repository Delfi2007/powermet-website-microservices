package com.powermet.analytics.dto;

import java.time.LocalDateTime;

public class AlertAcknowledgmentResponse {
    private Long alertId;
    private String status;
    private String acknowledgedBy;
    private LocalDateTime acknowledgedAt;
    private String message;
    private LocalDateTime timestamp;

    public AlertAcknowledgmentResponse() {}

    public Long getAlertId() { return alertId; }
    public void setAlertId(Long alertId) { this.alertId = alertId; }
    public void setAlertId(String alertId) { 
        try {
            this.alertId = Long.valueOf(alertId);
        } catch (NumberFormatException e) {
            // If it's not a valid number, generate a hash-based ID
            this.alertId = (long) alertId.hashCode();
        }
    }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAcknowledgedBy() { return acknowledgedBy; }
    public void setAcknowledgedBy(String acknowledgedBy) { this.acknowledgedBy = acknowledgedBy; }
    public LocalDateTime getAcknowledgedAt() { return acknowledgedAt; }
    public void setAcknowledgedAt(LocalDateTime acknowledgedAt) { this.acknowledgedAt = acknowledgedAt; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    // Additional setters needed by service
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}