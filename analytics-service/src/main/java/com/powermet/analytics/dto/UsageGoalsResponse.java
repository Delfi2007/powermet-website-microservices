package com.powermet.analytics.dto;

public class UsageGoalsResponse {
    private String status;
    private String message;
    private Double currentProgress;

    public UsageGoalsResponse() {}

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Double getCurrentProgress() { return currentProgress; }
    public void setCurrentProgress(Double currentProgress) { this.currentProgress = currentProgress; }
}