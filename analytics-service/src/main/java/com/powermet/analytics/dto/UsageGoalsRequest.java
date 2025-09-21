package com.powermet.analytics.dto;

public class UsageGoalsRequest {
    private String consumerId;
    private Double targetUsage;
    private String period;
    private String goalType;

    public UsageGoalsRequest() {}

    public String getConsumerId() { return consumerId; }
    public void setConsumerId(String consumerId) { this.consumerId = consumerId; }
    public Double getTargetUsage() { return targetUsage; }
    public void setTargetUsage(Double targetUsage) { this.targetUsage = targetUsage; }
    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }
    public String getGoalType() { return goalType; }
    public void setGoalType(String goalType) { this.goalType = goalType; }
}