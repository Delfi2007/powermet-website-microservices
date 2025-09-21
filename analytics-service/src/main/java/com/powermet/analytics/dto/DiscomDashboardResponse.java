package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.List;

public class DiscomDashboardResponse {
    private String region;
    private Integer totalMeters;
    private Integer activeMeters;
    private Double totalLoad;
    private String gridStatus;
    private List<String> alerts;
    private LocalDateTime timestamp;

    public DiscomDashboardResponse() {}

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public Integer getTotalMeters() { return totalMeters; }
    public void setTotalMeters(Integer totalMeters) { this.totalMeters = totalMeters; }
    public Integer getActiveMeters() { return activeMeters; }
    public void setActiveMeters(Integer activeMeters) { this.activeMeters = activeMeters; }
    public Double getTotalLoad() { return totalLoad; }
    public void setTotalLoad(Double totalLoad) { this.totalLoad = totalLoad; }
    public String getGridStatus() { return gridStatus; }
    public void setGridStatus(String gridStatus) { this.gridStatus = gridStatus; }
    public List<String> getAlerts() { return alerts; }
    public void setAlerts(List<String> alerts) { this.alerts = alerts; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}

class GridOverviewResponse {
    private Double totalCapacity;
    private Double currentLoad;
    private String status;
    private LocalDateTime timestamp;

    public GridOverviewResponse() {}

    public Double getTotalCapacity() { return totalCapacity; }
    public void setTotalCapacity(Double totalCapacity) { this.totalCapacity = totalCapacity; }
    public Double getCurrentLoad() { return currentLoad; }
    public void setCurrentLoad(Double currentLoad) { this.currentLoad = currentLoad; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}

class DeviceHierarchyResponse {
    private List<String> devices;
    private String hierarchyStructure;
    private LocalDateTime timestamp;

    public DeviceHierarchyResponse() {}

    public List<String> getDevices() { return devices; }
    public void setDevices(List<String> devices) { this.devices = devices; }
    public String getHierarchyStructure() { return hierarchyStructure; }
    public void setHierarchyStructure(String hierarchyStructure) { this.hierarchyStructure = hierarchyStructure; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}