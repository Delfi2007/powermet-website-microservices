package com.powermet.dataingestion.controller;

import com.powermet.dataingestion.dto.MeterDataRequest;
import com.powermet.dataingestion.dto.MeterDataResponse;
import com.powermet.dataingestion.dto.DeviceHealthResponse;
import com.powermet.ingestion.service.DataIngestionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/data")
@CrossOrigin(origins = "*")
public class DataIngestionController {
    
    @Autowired
    private DataIngestionService dataIngestionService;
    
    @PostMapping("/ingest")
    public ResponseEntity<?> ingestMeterData(@Valid @RequestBody MeterDataRequest request,
                                           HttpServletRequest httpRequest) {
        try {
            // Get client IP for audit
            String clientIp = getClientIpAddress(httpRequest);
            
            // Process the meter data
            MeterDataResponse response = dataIngestionService.processMeterData(request, clientIp);
            
            if (response.isSuccess()) {
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.badRequest().body(response);
            }
            
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new MeterDataResponse(false, "Data ingestion failed: " + e.getMessage(), null));
        }
    }
    
    @PostMapping("/bulk-ingest")
    public ResponseEntity<?> bulkIngestMeterData(@Valid @RequestBody List<MeterDataRequest> requests,
                                               HttpServletRequest httpRequest) {
        try {
            String clientIp = getClientIpAddress(httpRequest);
            List<MeterDataResponse> responses = dataIngestionService.processBulkMeterData(requests, clientIp);
            
            return ResponseEntity.ok(responses);
            
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new MeterDataResponse(false, "Bulk data ingestion failed: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/readings/{deviceId}")
    public ResponseEntity<?> getDeviceReadings(@PathVariable String deviceId,
                                             @RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "50") int size,
                                             @RequestParam(required = false) String startDate,
                                             @RequestParam(required = false) String endDate) {
        try {
            List<MeterDataResponse> readings = dataIngestionService.getDeviceReadings(deviceId, page, size, startDate, endDate);
            return ResponseEntity.ok(readings);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to retrieve readings: " + e.getMessage()));
        }
    }
    
    @GetMapping("/readings/latest/{deviceId}")
    public ResponseEntity<?> getLatestReading(@PathVariable String deviceId) {
        try {
            MeterDataResponse latest = dataIngestionService.getLatestReading(deviceId);
            if (latest != null) {
                return ResponseEntity.ok(latest);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to retrieve latest reading: " + e.getMessage()));
        }
    }
    
    @GetMapping("/health/{deviceId}")
    public ResponseEntity<?> getDeviceHealth(@PathVariable String deviceId) {
        try {
            DeviceHealthResponse health = dataIngestionService.getDeviceHealth(deviceId);
            return ResponseEntity.ok(health);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Failed to retrieve device health: " + e.getMessage()));
        }
    }
    
    @GetMapping("/validate/{deviceId}")
    public ResponseEntity<?> validateDevice(@PathVariable String deviceId,
                                          @RequestParam String authKey) {
        try {
            boolean isValid = dataIngestionService.validateDevice(deviceId, authKey);
            return ResponseEntity.ok(new ValidationResponse(isValid, 
                    isValid ? "Device is valid" : "Device validation failed"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Device validation failed: " + e.getMessage()));
        }
    }
    
    @PostMapping("/test-connection")
    public ResponseEntity<?> testConnection(@RequestBody TestConnectionRequest request) {
        try {
            boolean connectionOk = dataIngestionService.testDeviceConnection(request.getDeviceId());
            return ResponseEntity.ok(new TestConnectionResponse(connectionOk, 
                    connectionOk ? "Connection successful" : "Connection failed"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Connection test failed: " + e.getMessage()));
        }
    }
    
    // Utility method to get client IP address
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedForHeader = request.getHeader("X-Forwarded-For");
        if (xForwardedForHeader == null) {
            return request.getRemoteAddr();
        } else {
            return xForwardedForHeader.split(",")[0];
        }
    }
    
    // Response DTOs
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
    
    static class ValidationResponse {
        private boolean valid;
        private String message;
        
        public ValidationResponse(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
        
        public boolean isValid() { return valid; }
        public void setValid(boolean valid) { this.valid = valid; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
    
    static class TestConnectionRequest {
        private String deviceId;
        
        public String getDeviceId() { return deviceId; }
        public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    }
    
    static class TestConnectionResponse {
        private boolean connected;
        private String message;
        
        public TestConnectionResponse(boolean connected, String message) {
            this.connected = connected;
            this.message = message;
        }
        
        public boolean isConnected() { return connected; }
        public void setConnected(boolean connected) { this.connected = connected; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}