package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class PerformanceMetricsResponse {
    private String region;
    private Map<String, Object> systemPerformance;
    private Map<String, Object> networkMetrics;
    private Map<String, Object> deviceMetrics;
    private Double systemUptime;
    private Double dataQuality;
    private LocalDateTime timestamp;

    public PerformanceMetricsResponse() {}

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public Map<String, Object> getSystemPerformance() { return systemPerformance; }
    public void setSystemPerformance(Map<String, Object> systemPerformance) { this.systemPerformance = systemPerformance; }
    public Map<String, Object> getNetworkMetrics() { return networkMetrics; }
    public void setNetworkMetrics(Map<String, Object> networkMetrics) { this.networkMetrics = networkMetrics; }
    public Map<String, Object> getDeviceMetrics() { return deviceMetrics; }
    public void setDeviceMetrics(Map<String, Object> deviceMetrics) { this.deviceMetrics = deviceMetrics; }
    public Double getSystemUptime() { return systemUptime; }
    public void setSystemUptime(Double systemUptime) { this.systemUptime = systemUptime; }
    public Double getDataQuality() { return dataQuality; }
    public void setDataQuality(Double dataQuality) { this.dataQuality = dataQuality; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}