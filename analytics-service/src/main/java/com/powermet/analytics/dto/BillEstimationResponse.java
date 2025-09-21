package com.powermet.analytics.dto;

import java.time.LocalDateTime;

public class BillEstimationResponse {
    private String consumerId;
    private Double currentMonthUsage;
    private Double estimatedBill;
    private Double previousMonthBill;
    private Double projectedBill;
    private String tariffPlan;
    private Double ratePerUnit;
    private LocalDateTime billingPeriodStart;
    private LocalDateTime billingPeriodEnd;
    private String currency;

    public BillEstimationResponse() {}

    // Getters and setters
    public String getConsumerId() { return consumerId; }
    public void setConsumerId(String consumerId) { this.consumerId = consumerId; }

    public Double getCurrentMonthUsage() { return currentMonthUsage; }
    public void setCurrentMonthUsage(Double currentMonthUsage) { this.currentMonthUsage = currentMonthUsage; }

    public Double getEstimatedBill() { return estimatedBill; }
    public void setEstimatedBill(Double estimatedBill) { this.estimatedBill = estimatedBill; }

    public Double getPreviousMonthBill() { return previousMonthBill; }
    public void setPreviousMonthBill(Double previousMonthBill) { this.previousMonthBill = previousMonthBill; }

    public Double getProjectedBill() { return projectedBill; }
    public void setProjectedBill(Double projectedBill) { this.projectedBill = projectedBill; }

    public String getTariffPlan() { return tariffPlan; }
    public void setTariffPlan(String tariffPlan) { this.tariffPlan = tariffPlan; }

    public Double getRatePerUnit() { return ratePerUnit; }
    public void setRatePerUnit(Double ratePerUnit) { this.ratePerUnit = ratePerUnit; }

    public LocalDateTime getBillingPeriodStart() { return billingPeriodStart; }
    public void setBillingPeriodStart(LocalDateTime billingPeriodStart) { this.billingPeriodStart = billingPeriodStart; }

    public LocalDateTime getBillingPeriodEnd() { return billingPeriodEnd; }
    public void setBillingPeriodEnd(LocalDateTime billingPeriodEnd) { this.billingPeriodEnd = billingPeriodEnd; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}