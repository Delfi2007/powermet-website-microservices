package com.powermet.ingestion.dto;

import java.time.LocalDateTime;

public class DataIntegrityResult {
    private boolean integrityValid;
    private String message;
    private LocalDateTime timestamp;
    private String deviceId;

    public DataIntegrityResult() {
        this.timestamp = LocalDateTime.now();
    }

    public boolean isIntegrityValid() { return integrityValid; }
    public void setIntegrityValid(boolean integrityValid) { this.integrityValid = integrityValid; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
}