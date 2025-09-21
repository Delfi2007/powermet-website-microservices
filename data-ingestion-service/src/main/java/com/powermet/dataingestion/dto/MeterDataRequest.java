package com.powermet.dataingestion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MeterDataRequest {
    
    @NotBlank(message = "Device ID is required")
    private String deviceId;
    
    @NotNull(message = "Timestamp is required")
    private Long timestamp;
    
    @NotNull(message = "Voltage is required")
    private Double voltage;
    
    @NotNull(message = "Current is required")
    private Double current;
    
    @NotNull(message = "Power is required")
    private Double power;
    
    @NotNull(message = "Energy is required")
    private Double energy;
    
    @NotNull(message = "RSSI is required")
    private Integer rssi;
    
    // Optional fields
    private Double latitude;
    private Double longitude;
    private String authKey;
    
    // Constructors
    public MeterDataRequest() {}
    
    public MeterDataRequest(String deviceId, Long timestamp, Double voltage, Double current,
                           Double power, Double energy, Integer rssi) {
        this.deviceId = deviceId;
        this.timestamp = timestamp;
        this.voltage = voltage;
        this.current = current;
        this.power = power;
        this.energy = energy;
        this.rssi = rssi;
    }
    
    // Getters and Setters
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    
    public Long getTimestamp() { return timestamp; }
    public void setTimestamp(Long timestamp) { this.timestamp = timestamp; }
    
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
    
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public String getAuthKey() { return authKey; }
    public void setAuthKey(String authKey) { this.authKey = authKey; }
    
    // Additional getters for service compatibility
    public Double getReading() { return energy; } // Use energy as the main reading
    public String getUnit() { return "kWh"; } // Default unit
}