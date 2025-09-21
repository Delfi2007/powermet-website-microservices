package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class EnergyUsageResponse {
    private String meterId;
    private Double currentPower;
    private Double dailyUsage;
    private Double weeklyUsage;
    private Double monthlyUsage;
    private List<Map<String, Object>> hourlyData;
    private LocalDateTime timestamp;

    // Default constructor
    public EnergyUsageResponse() {}

    // Constructor
    public EnergyUsageResponse(String meterId, Double currentPower, Double dailyUsage, 
                              Double weeklyUsage, Double monthlyUsage, 
                              List<Map<String, Object>> hourlyData, LocalDateTime timestamp) {
        this.meterId = meterId;
        this.currentPower = currentPower;
        this.dailyUsage = dailyUsage;
        this.weeklyUsage = weeklyUsage;
        this.monthlyUsage = monthlyUsage;
        this.hourlyData = hourlyData;
        this.timestamp = timestamp;
    }

    // Getters and setters
    public String getMeterId() { return meterId; }
    public void setMeterId(String meterId) { this.meterId = meterId; }

    public Double getCurrentPower() { return currentPower; }
    public void setCurrentPower(Double currentPower) { this.currentPower = currentPower; }

    public Double getDailyUsage() { return dailyUsage; }
    public void setDailyUsage(Double dailyUsage) { this.dailyUsage = dailyUsage; }

    public Double getWeeklyUsage() { return weeklyUsage; }
    public void setWeeklyUsage(Double weeklyUsage) { this.weeklyUsage = weeklyUsage; }

    public Double getMonthlyUsage() { return monthlyUsage; }
    public void setMonthlyUsage(Double monthlyUsage) { this.monthlyUsage = monthlyUsage; }

    public List<Map<String, Object>> getHourlyData() { return hourlyData; }
    public void setHourlyData(List<Map<String, Object>> hourlyData) { this.hourlyData = hourlyData; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}