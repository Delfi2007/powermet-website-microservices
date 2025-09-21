package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class DeviceStatusResponse {
    private String region;
    private Integer totalDevices;
    private Integer activeDevices;
    private Integer inactiveDevices;
    private Integer alertingDevices;
    private Map<String, Object> statusBreakdown;
    private LocalDateTime timestamp;
    private Integer onlineDevices;
    private Integer offlineDevices;
    private Integer maintenanceRequired;

    public DeviceStatusResponse() {}

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public Integer getTotalDevices() { return totalDevices; }
    public void setTotalDevices(Integer totalDevices) { this.totalDevices = totalDevices; }
    public Integer getActiveDevices() { return activeDevices; }
    public void setActiveDevices(Integer activeDevices) { this.activeDevices = activeDevices; }
    public Integer getInactiveDevices() { return inactiveDevices; }
    public void setInactiveDevices(Integer inactiveDevices) { this.inactiveDevices = inactiveDevices; }
    public Integer getAlertingDevices() { return alertingDevices; }
    public void setAlertingDevices(Integer alertingDevices) { this.alertingDevices = alertingDevices; }
    public Map<String, Object> getStatusBreakdown() { return statusBreakdown; }
    public void setStatusBreakdown(Map<String, Object> statusBreakdown) { this.statusBreakdown = statusBreakdown; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    // Additional getters/setters needed by service
    public Integer getOnlineDevices() { return onlineDevices; }
    public void setOnlineDevices(Integer onlineDevices) { this.onlineDevices = onlineDevices; }
    public Integer getOfflineDevices() { return offlineDevices; }
    public void setOfflineDevices(Integer offlineDevices) { this.offlineDevices = offlineDevices; }
    public Integer getMaintenanceRequired() { return maintenanceRequired; }
    public void setMaintenanceRequired(Integer maintenanceRequired) { this.maintenanceRequired = maintenanceRequired; }
}