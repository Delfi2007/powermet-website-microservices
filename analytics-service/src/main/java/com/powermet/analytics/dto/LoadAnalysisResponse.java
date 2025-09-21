package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class LoadAnalysisResponse {
    private String region;
    private Integer hours;
    private List<Map<String, Object>> loadData;
    private Map<String, Object> peakHours;
    private Double averageLoad;
    private Double peakLoad;
    private LocalDateTime timestamp;
    private Double loadFactor;

    public LoadAnalysisResponse() {}

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public Integer getHours() { return hours; }
    public void setHours(Integer hours) { this.hours = hours; }
    public List<Map<String, Object>> getLoadData() { return loadData; }
    public void setLoadData(List<Map<String, Object>> loadData) { this.loadData = loadData; }
    public Map<String, Object> getPeakHours() { return peakHours; }
    public void setPeakHours(Map<String, Object> peakHours) { this.peakHours = peakHours; }
    public Double getAverageLoad() { return averageLoad; }
    public void setAverageLoad(Double averageLoad) { this.averageLoad = averageLoad; }
    public Double getPeakLoad() { return peakLoad; }
    public void setPeakLoad(Double peakLoad) { this.peakLoad = peakLoad; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    // Additional getters/setters needed by service
    public Double getLoadFactor() { return loadFactor; }
    public void setLoadFactor(Double loadFactor) { this.loadFactor = loadFactor; }
}