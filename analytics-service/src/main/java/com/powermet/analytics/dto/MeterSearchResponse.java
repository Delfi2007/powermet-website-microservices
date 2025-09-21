package com.powermet.analytics.dto;

import java.time.LocalDateTime;

public class MeterSearchResponse {
    private String deviceId;
    private String location;
    private String consumerId;
    private String status;
    private String meterType;
    private Double lastReading;
    private String lastReadingTime;
    private LocalDateTime timestamp;

    public MeterSearchResponse() {}

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getConsumerId() { return consumerId; }
    public void setConsumerId(String consumerId) { this.consumerId = consumerId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMeterType() { return meterType; }
    public void setMeterType(String meterType) { this.meterType = meterType; }
    public Double getLastReading() { return lastReading; }
    public void setLastReading(Double lastReading) { this.lastReading = lastReading; }
    public String getLastReadingTime() { return lastReadingTime; }
    public void setLastReadingTime(String lastReadingTime) { this.lastReadingTime = lastReadingTime; }
    
    // Additional setters needed by service
    public void setMeterId(String meterId) { this.deviceId = meterId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}