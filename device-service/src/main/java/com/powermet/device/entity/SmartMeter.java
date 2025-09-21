package com.powermet.device.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "smart_meters")
public class SmartMeter {
    
    @Id
    private String deviceId;
    
    @Column(name = "consumer_id")
    private String consumerId;
    
    @Column(name = "location")
    private String location;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "last_reading_time")
    private LocalDateTime lastReadingTime;
    
    @Column(name = "last_reading_value")
    private Double lastReadingValue;
    
    @Column(name = "installation_date")
    private LocalDateTime installationDate;
    
    @Column(name = "meter_type")
    private String meterType;
    
    @Column(name = "firmware_version")
    private String firmwareVersion;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public SmartMeter() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    
    public String getConsumerId() { return consumerId; }
    public void setConsumerId(String consumerId) { this.consumerId = consumerId; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getLastReadingTime() { return lastReadingTime; }
    public void setLastReadingTime(LocalDateTime lastReadingTime) { this.lastReadingTime = lastReadingTime; }
    
    public Double getLastReadingValue() { return lastReadingValue; }
    public void setLastReadingValue(Double lastReadingValue) { this.lastReadingValue = lastReadingValue; }
    
    public LocalDateTime getInstallationDate() { return installationDate; }
    public void setInstallationDate(LocalDateTime installationDate) { this.installationDate = installationDate; }
    
    public String getMeterType() { return meterType; }
    public void setMeterType(String meterType) { this.meterType = meterType; }
    
    public String getFirmwareVersion() { return firmwareVersion; }
    public void setFirmwareVersion(String firmwareVersion) { this.firmwareVersion = firmwareVersion; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}