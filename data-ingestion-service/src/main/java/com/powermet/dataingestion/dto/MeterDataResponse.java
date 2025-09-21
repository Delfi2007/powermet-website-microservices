package com.powermet.dataingestion.dto;

import java.time.LocalDateTime;

public class MeterDataResponse {
    private boolean success;
    private String message;
    private String readingId;
    private LocalDateTime timestamp;
    private String deviceId;
    private Double voltage;
    private Double current;
    private Double power;
    private Double energy;
    private Integer rssi;
    private Integer signalQuality;
    private boolean tamperDetected;
    
    // Constructors
    public MeterDataResponse() {}
    
    public MeterDataResponse(boolean success, String message, String readingId) {
        this.success = success;
        this.message = message;
        this.readingId = readingId;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters and Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public String getReadingId() { return readingId; }
    public void setReadingId(String readingId) { this.readingId = readingId; }
    
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    
    public Double getVoltage() { return voltage; }
    public void setVoltage(Double voltage) { this.voltage = voltage; }
    
    public Double getCurrent() { return current; }
    public void setCurrent(Double current) { this.current = current; }
    
    public Double getPower() { return power; }
    public void setPower(Double power) { this.power = power; }
    
    public Double getEnergy() { return energy; }
    public void setEnergy(Double energy) { this.energy = energy; }
    
    public Integer getRssi() { return rssi; }
    public void setRssi(Integer rssi) { this.rssi = rssi; }
    
    public Integer getSignalQuality() { return signalQuality; }
    public void setSignalQuality(Integer signalQuality) { this.signalQuality = signalQuality; }
    
    public boolean isTamperDetected() { return tamperDetected; }
    public void setTamperDetected(boolean tamperDetected) { this.tamperDetected = tamperDetected; }
    
    // Additional getters/setters for service compatibility
    public Double getReading() { return energy; }
    public void setReading(Double reading) { this.energy = reading; }
    public String getUnit() { return "kWh"; }
    public void setUnit(String unit) { /* unit is fixed for now */ }
    public String getStatus() { return success ? "SUCCESS" : "ERROR"; }
    public void setStatus(String status) { this.success = "SUCCESS".equals(status); }
    public String getLocation() { return "Unknown"; }
    public void setLocation(String location) { /* location not stored in this DTO */ }
}