package com.powermet.analytics.controller;

import com.powermet.analytics.dto.*;
import com.powermet.analytics.service.ConsumerDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/consumer")
@PreAuthorize("hasRole('CONSUMER')")
@CrossOrigin(origins = "*")
public class ConsumerDashboardController {
    
    @Autowired
    private ConsumerDashboardService consumerDashboardService;
    
    @GetMapping("/dashboard/{userId}")
    public ResponseEntity<?> getConsumerDashboard(@PathVariable Long userId) {
        try {
            ConsumerDashboardResponse dashboard = consumerDashboardService.getConsumerDashboard(userId);
            return ResponseEntity.ok(dashboard);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to load dashboard: " + e.getMessage()));
        }
    }
    
    @GetMapping("/energy-usage/{userId}")
    public ResponseEntity<?> getEnergyUsage(@PathVariable Long userId,
                                          @RequestParam(defaultValue = "24") int hours) {
        try {
            EnergyUsageResponse usage = consumerDashboardService.getEnergyUsage(userId, hours);
            return ResponseEntity.ok(usage);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get energy usage: " + e.getMessage()));
        }
    }
    
    @GetMapping("/current-readings/{userId}")
    public ResponseEntity<?> getCurrentReadings(@PathVariable Long userId) {
        try {
            CurrentReadingsResponse readings = consumerDashboardService.getCurrentReadings(userId);
            return ResponseEntity.ok(readings);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get current readings: " + e.getMessage()));
        }
    }
    
    @GetMapping("/energy-trends/{userId}")
    public ResponseEntity<?> getEnergyTrends(@PathVariable Long userId,
                                           @RequestParam(defaultValue = "30") int days) {
        try {
            EnergyTrendsResponse trends = consumerDashboardService.getEnergyTrends(userId, days);
            return ResponseEntity.ok(trends);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get energy trends: " + e.getMessage()));
        }
    }
    
    @GetMapping("/bill-estimation/{userId}")
    public ResponseEntity<?> getBillEstimation(@PathVariable Long userId) {
        try {
            BillEstimationResponse bill = consumerDashboardService.getBillEstimation(userId);
            return ResponseEntity.ok(bill);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to estimate bill: " + e.getMessage()));
        }
    }
    
    @GetMapping("/power-quality/{userId}")
    public ResponseEntity<?> getPowerQuality(@PathVariable Long userId,
                                           @RequestParam(defaultValue = "1") int hours) {
        try {
            PowerQualityResponse quality = consumerDashboardService.getPowerQuality(userId, hours);
            return ResponseEntity.ok(quality);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get power quality: " + e.getMessage()));
        }
    }
    
    @GetMapping("/consumption-comparison/{userId}")
    public ResponseEntity<?> getConsumptionComparison(@PathVariable Long userId) {
        try {
            ConsumptionComparisonResponse comparison = consumerDashboardService.getConsumptionComparison(userId);
            return ResponseEntity.ok(comparison);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get consumption comparison: " + e.getMessage()));
        }
    }
    
    @GetMapping("/alerts/{userId}")
    public ResponseEntity<?> getConsumerAlerts(@PathVariable Long userId) {
        try {
            List<ConsumerAlertResponse> alerts = consumerDashboardService.getConsumerAlerts(userId);
            return ResponseEntity.ok(alerts);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get alerts: " + e.getMessage()));
        }
    }
    
    @GetMapping("/energy-forecast/{userId}")
    public ResponseEntity<?> getEnergyForecast(@PathVariable Long userId,
                                             @RequestParam(defaultValue = "7") int days) {
        try {
            EnergyForecastResponse forecast = consumerDashboardService.getEnergyForecast(userId, days);
            return ResponseEntity.ok(forecast);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get energy forecast: " + e.getMessage()));
        }
    }
    
    @PostMapping("/usage-goals/{userId}")
    public ResponseEntity<?> setUsageGoals(@PathVariable Long userId,
                                         @RequestBody UsageGoalsRequest request) {
        try {
            UsageGoalsResponse goals = consumerDashboardService.setUsageGoals(userId, request);
            return ResponseEntity.ok(goals);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to set usage goals: " + e.getMessage()));
        }
    }
    
    @GetMapping("/export-data/{userId}")
    public ResponseEntity<?> exportEnergyData(@PathVariable Long userId,
                                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
                                            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
                                            @RequestParam(defaultValue = "CSV") String format) {
        try {
            ExportDataResponse export = consumerDashboardService.exportEnergyData(userId, startDate, endDate, format);
            return ResponseEntity.ok(export);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to export data: " + e.getMessage()));
        }
    }
    
    // Helper class for error responses
    static class ErrorResponse {
        private String error;
        private long timestamp = System.currentTimeMillis();
        
        public ErrorResponse(String error) {
            this.error = error;
        }
        
        public String getError() { return error; }
        public void setError(String error) { this.error = error; }
        public long getTimestamp() { return timestamp; }
        public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    }
}