package com.powermet.dataingestion.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class DeviceHealthResponse {
    private String deviceId;
    private String healthStatus;
    private Double batteryLevel;
    private Double signalStrength;
    private LocalDateTime lastCommunication;
    private Map<String, Object> diagnostics;
    private String uptime;

    public DeviceHealthResponse() {}

    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public String getHealthStatus() { return healthStatus; }
    public void setHealthStatus(String healthStatus) { this.healthStatus = healthStatus; }
    public Double getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(Double batteryLevel) { this.batteryLevel = batteryLevel; }
    public Double getSignalStrength() { return signalStrength; }
    public void setSignalStrength(Double signalStrength) { this.signalStrength = signalStrength; }
    public LocalDateTime getLastCommunication() { return lastCommunication; }
    public void setLastCommunication(LocalDateTime lastCommunication) { this.lastCommunication = lastCommunication; }
    public Map<String, Object> getDiagnostics() { return diagnostics; }
    public void setDiagnostics(Map<String, Object> diagnostics) { this.diagnostics = diagnostics; }
    public String getUptime() { return uptime; }
    public void setUptime(String uptime) { this.uptime = uptime; }
}