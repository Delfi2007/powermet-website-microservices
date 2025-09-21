package com.powermet.ingestion.dto;

import java.time.LocalDateTime;

public class DataValidationResult {
    private boolean valid;
    private String message;
    private LocalDateTime timestamp;
    private String deviceId;

    public DataValidationResult() {
        this.timestamp = LocalDateTime.now();
    }

    public boolean isValid() { return valid; }
    public void setValid(boolean valid) { this.valid = valid; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
}