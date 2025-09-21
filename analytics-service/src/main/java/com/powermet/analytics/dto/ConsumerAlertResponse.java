package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.List;

public class ConsumerAlertResponse {
    private String consumerId;
    private List<String> alerts;
    private String severity;
    private LocalDateTime timestamp;

    public ConsumerAlertResponse() {}

    public String getConsumerId() { return consumerId; }
    public void setConsumerId(String consumerId) { this.consumerId = consumerId; }
    public List<String> getAlerts() { return alerts; }
    public void setAlerts(List<String> alerts) { this.alerts = alerts; }
    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}