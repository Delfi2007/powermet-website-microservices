package com.powermet.analytics.dto;

import java.time.LocalDateTime;

public class TamperAlertResponse {
    private Long alertId;
    private String deviceId;
    private String alertType;
    private String severity;
    private String description;
    private LocalDateTime detectedAt;
    private boolean resolved;
    private LocalDateTime resolvedAt;
    private String location;
    private String meterId;
    private LocalDateTime timestamp;

    public TamperAlertResponse() {}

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
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public String getAlertType() { return alertType; }
    public void setAlertType(String alertType) { this.alertType = alertType; }
    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDateTime getDetectedAt() { return detectedAt; }
    public void setDetectedAt(LocalDateTime detectedAt) { this.detectedAt = detectedAt; }
    public boolean isResolved() { return resolved; }
    public void setResolved(boolean resolved) { this.resolved = resolved; }
    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    // Additional getters/setters needed by service
    public String getMeterId() { return meterId; }
    public void setMeterId(String meterId) { this.meterId = meterId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}