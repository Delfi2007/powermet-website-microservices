package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class PowerQualityMonitoringResponse {
    private String region;
    private Map<String, Object> voltageQuality;
    private Map<String, Object> frequencyQuality;
    private Map<String, Object> harmonicDistortion;
    private Double averageVoltage;
    private Double averageFrequency;
    private String qualityStatus;
    private LocalDateTime timestamp;
    private Double frequency;
    private Double powerFactor;
    private Double qualityIndex;

    public PowerQualityMonitoringResponse() {}

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public Map<String, Object> getVoltageQuality() { return voltageQuality; }
    public void setVoltageQuality(Map<String, Object> voltageQuality) { this.voltageQuality = voltageQuality; }
    public Map<String, Object> getFrequencyQuality() { return frequencyQuality; }
    public void setFrequencyQuality(Map<String, Object> frequencyQuality) { this.frequencyQuality = frequencyQuality; }
    public Map<String, Object> getHarmonicDistortion() { return harmonicDistortion; }
    public void setHarmonicDistortion(Map<String, Object> harmonicDistortion) { this.harmonicDistortion = harmonicDistortion; }
    public Double getAverageVoltage() { return averageVoltage; }
    public void setAverageVoltage(Double averageVoltage) { this.averageVoltage = averageVoltage; }
    public Double getAverageFrequency() { return averageFrequency; }
    public void setAverageFrequency(Double averageFrequency) { this.averageFrequency = averageFrequency; }
    public String getQualityStatus() { return qualityStatus; }
    public void setQualityStatus(String qualityStatus) { this.qualityStatus = qualityStatus; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    // Additional getters/setters needed by service
    public Double getFrequency() { return frequency; }
    public void setFrequency(Double frequency) { this.frequency = frequency; }
    public Double getPowerFactor() { return powerFactor; }
    public void setPowerFactor(Double powerFactor) { this.powerFactor = powerFactor; }
    public Double getQualityIndex() { return qualityIndex; }
    public void setQualityIndex(Double qualityIndex) { this.qualityIndex = qualityIndex; }
}