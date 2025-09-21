package com.powermet.analytics.controller;

import com.powermet.analytics.dto.DiscomDashboardResponse;
import com.powermet.analytics.dto.TamperAlertResponse;
import com.powermet.analytics.dto.EnergyTheftResponse;
import com.powermet.analytics.dto.LoadAnalysisResponse;
import com.powermet.analytics.dto.PowerQualityMonitoringResponse;
import com.powermet.analytics.dto.DeviceStatusResponse;
import com.powermet.analytics.dto.RevenueAnalyticsResponse;
import com.powermet.analytics.dto.DemandForecastResponse;
import com.powermet.analytics.dto.AlertAcknowledgmentResponse;
import com.powermet.analytics.dto.AlertResolutionResponse;
import com.powermet.analytics.dto.MeterSearchResponse;
import com.powermet.analytics.dto.PerformanceMetricsResponse;
import com.powermet.analytics.service.DiscomDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/discom")
@PreAuthorize("hasAnyRole('DISCOM_OPERATOR', 'DISCOM_ADMIN')")
@CrossOrigin(origins = "*")
public class DiscomDashboardController {
    
    @Autowired
    private DiscomDashboardService discomDashboardService;
    
    @GetMapping("/dashboard/{region}")
    public ResponseEntity<?> getDiscomDashboard(@PathVariable String region) {
        try {
            DiscomDashboardResponse dashboard = discomDashboardService.getDiscomDashboard(region);
            return ResponseEntity.ok(dashboard);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to load DISCOM dashboard: " + e.getMessage()));
        }
    }
    
    @GetMapping("/grid-overview/{region}")
    public ResponseEntity<?> getGridOverview(@PathVariable String region) {
        try {
            com.powermet.analytics.dto.response.GridOverviewResponse overview = discomDashboardService.getGridOverview(region);
            return ResponseEntity.ok(overview);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get grid overview: " + e.getMessage()));
        }
    }
    
    @GetMapping("/device-hierarchy/{region}")
    public ResponseEntity<?> getDeviceHierarchy(@PathVariable String region,
                                              @RequestParam(required = false) String circle,
                                              @RequestParam(required = false) String division,
                                              @RequestParam(required = false) String subdivision) {
        try {
            com.powermet.analytics.dto.response.DeviceHierarchyResponse hierarchy = discomDashboardService.getDeviceHierarchy(region, circle, division, subdivision);
            return ResponseEntity.ok(hierarchy);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get device hierarchy: " + e.getMessage()));
        }
    }
    
    @GetMapping("/tamper-alerts/{region}")
    public ResponseEntity<?> getTamperAlerts(@PathVariable String region) {
        try {
            List<TamperAlertResponse> alerts = discomDashboardService.getTamperAlerts(region);
            return ResponseEntity.ok(alerts);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get tamper alerts: " + e.getMessage()));
        }
    }
    
    @GetMapping("/energy-theft-detection/{region}")
    public ResponseEntity<?> getEnergyTheftDetection(@PathVariable String region) {
        try {
            EnergyTheftResponse theft = discomDashboardService.getEnergyTheftDetection(region);
            return ResponseEntity.ok(theft);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get energy theft detection: " + e.getMessage()));
        }
    }
    
    @GetMapping("/load-analysis/{region}")
    public ResponseEntity<?> getLoadAnalysis(@PathVariable String region,
                                           @RequestParam(defaultValue = "24") int hours) {
        try {
            LoadAnalysisResponse analysis = discomDashboardService.getLoadAnalysis(region, hours);
            return ResponseEntity.ok(analysis);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get load analysis: " + e.getMessage()));
        }
    }
    
    @GetMapping("/power-quality-monitoring/{region}")
    public ResponseEntity<?> getPowerQualityMonitoring(@PathVariable String region) {
        try {
            PowerQualityMonitoringResponse monitoring = discomDashboardService.getPowerQualityMonitoring(region);
            return ResponseEntity.ok(monitoring);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get power quality monitoring: " + e.getMessage()));
        }
    }
    
    @GetMapping("/device-status/{region}")
    public ResponseEntity<?> getDeviceStatus(@PathVariable String region) {
        try {
            DeviceStatusResponse status = discomDashboardService.getDeviceStatus(region);
            return ResponseEntity.ok(status);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get device status: " + e.getMessage()));
        }
    }
    
    @GetMapping("/revenue-analytics/{region}")
    public ResponseEntity<?> getRevenueAnalytics(@PathVariable String region,
                                                @RequestParam(defaultValue = "30") int days) {
        try {
            RevenueAnalyticsResponse revenue = discomDashboardService.getRevenueAnalytics(region, days);
            return ResponseEntity.ok(revenue);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get revenue analytics: " + e.getMessage()));
        }
    }
    
    @GetMapping("/demand-forecasting/{region}")
    public ResponseEntity<?> getDemandForecasting(@PathVariable String region,
                                                 @RequestParam(defaultValue = "7") int days) {
        try {
            DemandForecastResponse forecast = discomDashboardService.getDemandForecasting(region, days);
            return ResponseEntity.ok(forecast);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get demand forecasting: " + e.getMessage()));
        }
    }
    
    @PostMapping("/acknowledge-alert/{alertId}")
    public ResponseEntity<?> acknowledgeAlert(@PathVariable Long alertId,
                                            @RequestParam String acknowledgedBy) {
        try {
            AlertAcknowledgmentResponse response = discomDashboardService.acknowledgeAlert(alertId, acknowledgedBy);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to acknowledge alert: " + e.getMessage()));
        }
    }
    
    @PostMapping("/resolve-alert/{alertId}")
    public ResponseEntity<?> resolveAlert(@PathVariable Long alertId,
                                        @RequestParam String resolvedBy,
                                        @RequestParam String resolutionNote) {
        try {
            AlertResolutionResponse response = discomDashboardService.resolveAlert(alertId, resolvedBy, resolutionNote);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to resolve alert: " + e.getMessage()));
        }
    }
    
    @GetMapping("/meter-search")
    @PreAuthorize("hasAnyRole('DISCOM_OPERATOR', 'DISCOM_ADMIN')")
    public ResponseEntity<?> searchMeters(@RequestParam String query,
                                        @RequestParam(defaultValue = "device_id") String searchType) {
        try {
            List<MeterSearchResponse> results = discomDashboardService.searchMeters(query, searchType);
            return ResponseEntity.ok(results);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to search meters: " + e.getMessage()));
        }
    }
    
    @GetMapping("/performance-metrics/{region}")
    public ResponseEntity<?> getPerformanceMetrics(@PathVariable String region) {
        try {
            PerformanceMetricsResponse metrics = discomDashboardService.getPerformanceMetrics(region);
            return ResponseEntity.ok(metrics);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to get performance metrics: " + e.getMessage()));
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