package com.powermet.analytics.dto;

import java.time.LocalDateTime;

public class AlertResolutionResponse {
    private Long alertId;
    private String status;
    private String resolvedBy;
    private String resolutionNote;
    private LocalDateTime resolvedAt;
    private String message;
    private LocalDateTime timestamp;

    public AlertResolutionResponse() {}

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
    public String getResolvedBy() { return resolvedBy; }
    public void setResolvedBy(String resolvedBy) { this.resolvedBy = resolvedBy; }
    public String getResolutionNote() { return resolutionNote; }
    public void setResolutionNote(String resolutionNote) { this.resolutionNote = resolutionNote; }
    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    // Additional setters needed by service
    public void setResolutionNotes(String resolutionNotes) { this.resolutionNote = resolutionNotes; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}