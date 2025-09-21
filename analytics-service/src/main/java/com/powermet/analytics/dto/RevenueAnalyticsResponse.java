package com.powermet.analytics.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class RevenueAnalyticsResponse {
    private String region;
    private Integer days;
    private Double totalRevenue;
    private Double projectedRevenue;
    private Map<String, Object> revenueBreakdown;
    private Map<String, Object> collectionEfficiency;
    private LocalDateTime timestamp;
    private Double currentMonthRevenue;
    private Double previousMonthRevenue;
    private Double growthPercentage;
    private String currency;

    public RevenueAnalyticsResponse() {}

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public Integer getDays() { return days; }
    public void setDays(Integer days) { this.days = days; }
    public Double getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(Double totalRevenue) { this.totalRevenue = totalRevenue; }
    public Double getProjectedRevenue() { return projectedRevenue; }
    public void setProjectedRevenue(Double projectedRevenue) { this.projectedRevenue = projectedRevenue; }
    public Map<String, Object> getRevenueBreakdown() { return revenueBreakdown; }
    public void setRevenueBreakdown(Map<String, Object> revenueBreakdown) { this.revenueBreakdown = revenueBreakdown; }
    public Map<String, Object> getCollectionEfficiency() { return collectionEfficiency; }
    public void setCollectionEfficiency(Map<String, Object> collectionEfficiency) { this.collectionEfficiency = collectionEfficiency; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    // Additional getters/setters needed by service
    public Double getCurrentMonthRevenue() { return currentMonthRevenue; }
    public void setCurrentMonthRevenue(Double currentMonthRevenue) { this.currentMonthRevenue = currentMonthRevenue; }
    public Double getPreviousMonthRevenue() { return previousMonthRevenue; }
    public void setPreviousMonthRevenue(Double previousMonthRevenue) { this.previousMonthRevenue = previousMonthRevenue; }
    public Double getGrowthPercentage() { return growthPercentage; }
    public void setGrowthPercentage(Double growthPercentage) { this.growthPercentage = growthPercentage; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}