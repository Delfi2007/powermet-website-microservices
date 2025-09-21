package com.powermet.analytics.dto;

import java.time.LocalDateTime;

public class CurrentReadingsResponse {
    private String meterId;
    private Double voltage;
    private Double current;
    private Double power;
    private Double frequency;
    private Double powerFactor;
    private Double temperature;
    private Double humidity;
    private LocalDateTime timestamp;
    private String status;

    // Default constructor
    public CurrentReadingsResponse() {}

    // Constructor
    public CurrentReadingsResponse(String meterId, Double voltage, Double current, Double power,
                                 Double frequency, Double powerFactor, Double temperature,
                                 Double humidity, LocalDateTime timestamp, String status) {
        this.meterId = meterId;
        this.voltage = voltage;
        this.current = current;
        this.power = power;
        this.frequency = frequency;
        this.powerFactor = powerFactor;
        this.temperature = temperature;
        this.humidity = humidity;
        this.timestamp = timestamp;
        this.status = status;
    }

    // Getters and setters
    public String getMeterId() { return meterId; }
    public void setMeterId(String meterId) { this.meterId = meterId; }

    public Double getVoltage() { return voltage; }
    public void setVoltage(Double voltage) { this.voltage = voltage; }

    public Double getCurrent() { return current; }
    public void setCurrent(Double current) { this.current = current; }

    public Double getPower() { return power; }
    public void setPower(Double power) { this.power = power; }

    public Double getFrequency() { return frequency; }
    public void setFrequency(Double frequency) { this.frequency = frequency; }

    public Double getPowerFactor() { return powerFactor; }
    public void setPowerFactor(Double powerFactor) { this.powerFactor = powerFactor; }

    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }

    public Double getHumidity() { return humidity; }
    public void setHumidity(Double humidity) { this.humidity = humidity; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}