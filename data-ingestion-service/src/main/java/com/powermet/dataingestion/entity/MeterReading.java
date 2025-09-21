package com.powermet.dataingestion.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Document(collection = "meter_readings")
public class MeterReading {
    
    @Id
    private String id;
    
    @NotBlank
    @Indexed
    private String deviceId;
    
    @NotNull
    @Indexed
    private Long timestamp; // STM32 HAL_GetTick() timestamp
    
    @NotNull
    private Double voltage;
    
    @NotNull
    private Double current;
    
    @NotNull
    private Double power;
    
    @NotNull
    private Double energy;
    
    @NotNull
    private Integer rssi;
    
    @Indexed
    private LocalDateTime receivedAt = LocalDateTime.now();
    
    // Data integrity fields
    private String dataHash; // Hash of the original data for integrity verification
    
    private String signature; // Digital signature for authenticity
    
    private boolean tamperFlag = false;
    
    private boolean validated = true;
    
    // Geolocation (if available)
    private Double latitude;
    
    private Double longitude;
    
    // Quality metrics
    private Integer signalQuality; // 1-5 rating
    
    private Double powerFactor;
    
    private Double frequency;
    
    // Audit fields
    private String sourceIp;
    
    private String processingStatus = "PROCESSED";
    
    private LocalDateTime processedAt = LocalDateTime.now();
    
    private String errorMessage;
    
    // Constructors
    public MeterReading() {}
    
    public MeterReading(String deviceId, Long timestamp, Double voltage, Double current, 
                       Double power, Double energy, Integer rssi) {
        this.deviceId = deviceId;
        this.timestamp = timestamp;
        this.voltage = voltage;
        this.current = current;
        this.power = power;
        this.energy = energy;
        this.rssi = rssi;
        this.calculateDerivedMetrics();
    }
    
    // Business methods
    public void calculateDerivedMetrics() {
        // Calculate power factor
        if (voltage != null && current != null && power != null && 
            voltage > 0 && current > 0) {
            double apparentPower = voltage * current;
            this.powerFactor = apparentPower > 0 ? power / apparentPower : 0.0;
        }
        
        // Calculate signal quality rating
        if (rssi != null) {
            if (rssi >= -70) {
                this.signalQuality = 5; // Excellent
            } else if (rssi >= -80) {
                this.signalQuality = 4; // Good
            } else if (rssi >= -90) {
                this.signalQuality = 3; // Fair
            } else if (rssi >= -100) {
                this.signalQuality = 2; // Poor
            } else {
                this.signalQuality = 1; // Very Poor
            }
        }
        
        // Set frequency (assuming 50Hz for Indian grid)
        this.frequency = 50.0;
    }
    
    public void markAsTampered(String reason) {
        this.tamperFlag = true;
        this.validated = false;
        this.errorMessage = "Tamper detected: " + reason;
        this.processingStatus = "TAMPERED";
    }
    
    public void markAsInvalid(String reason) {
        this.validated = false;
        this.errorMessage = "Validation failed: " + reason;
        this.processingStatus = "INVALID";
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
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
    
    public LocalDateTime getReceivedAt() { return receivedAt; }
    public void setReceivedAt(LocalDateTime receivedAt) { this.receivedAt = receivedAt; }
    
    public String getDataHash() { return dataHash; }
    public void setDataHash(String dataHash) { this.dataHash = dataHash; }
    
    public String getSignature() { return signature; }
    public void setSignature(String signature) { this.signature = signature; }
    
    public boolean isTamperFlag() { return tamperFlag; }
    public void setTamperFlag(boolean tamperFlag) { this.tamperFlag = tamperFlag; }
    
    public boolean isValidated() { return validated; }
    public void setValidated(boolean validated) { this.validated = validated; }
    
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public Integer getSignalQuality() { return signalQuality; }
    public void setSignalQuality(Integer signalQuality) { this.signalQuality = signalQuality; }
    
    public Double getPowerFactor() { return powerFactor; }
    public void setPowerFactor(Double powerFactor) { this.powerFactor = powerFactor; }
    
    public Double getFrequency() { return frequency; }
    public void setFrequency(Double frequency) { this.frequency = frequency; }
    
    public String getSourceIp() { return sourceIp; }
    public void setSourceIp(String sourceIp) { this.sourceIp = sourceIp; }
    
    public String getProcessingStatus() { return processingStatus; }
    public void setProcessingStatus(String processingStatus) { this.processingStatus = processingStatus; }
    
    public LocalDateTime getProcessedAt() { return processedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }
    
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}