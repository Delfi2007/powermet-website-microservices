package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class EnergyTrendsResponse {
    private String meterId;
    private List<Map<String, Object>> dailyTrends;
    private List<Map<String, Object>> weeklyTrends;
    private List<Map<String, Object>> monthlyTrends;
    private Double averageUsage;
    private Double peakUsage;
    private String trendDirection;
    private LocalDateTime lastUpdated;

    public EnergyTrendsResponse() {}

    // Getters and setters
    public String getMeterId() { return meterId; }
    public void setMeterId(String meterId) { this.meterId = meterId; }

    public List<Map<String, Object>> getDailyTrends() { return dailyTrends; }
    public void setDailyTrends(List<Map<String, Object>> dailyTrends) { this.dailyTrends = dailyTrends; }

    public List<Map<String, Object>> getWeeklyTrends() { return weeklyTrends; }
    public void setWeeklyTrends(List<Map<String, Object>> weeklyTrends) { this.weeklyTrends = weeklyTrends; }

    public List<Map<String, Object>> getMonthlyTrends() { return monthlyTrends; }
    public void setMonthlyTrends(List<Map<String, Object>> monthlyTrends) { this.monthlyTrends = monthlyTrends; }

    public Double getAverageUsage() { return averageUsage; }
    public void setAverageUsage(Double averageUsage) { this.averageUsage = averageUsage; }

    public Double getPeakUsage() { return peakUsage; }
    public void setPeakUsage(Double peakUsage) { this.peakUsage = peakUsage; }

    public String getTrendDirection() { return trendDirection; }
    public void setTrendDirection(String trendDirection) { this.trendDirection = trendDirection; }

    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}