package com.powermet.device.service;

import com.powermet.device.entity.DeviceAlert;
import com.powermet.device.repository.DeviceAlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

@Service
public class TamperDetectionService {
    
    private static final Logger logger = LoggerFactory.getLogger(TamperDetectionService.class);
    
    @Autowired
    private DeviceAlertRepository deviceAlertRepository;
    
    public Map<String, Object> detectTamper(String deviceId, Map<String, Object> readings) {
        logger.info("Detecting tamper for device: {}", deviceId);
        
        Map<String, Object> result = new HashMap<>();
        
        try {
            boolean tamperDetected = false;
            String tamperType = "NONE";
            String description = "No tamper detected";
            
            // Basic tamper detection logic
            if (readings != null) {
                Object voltage = readings.get("voltage");
                Object current = readings.get("current");
                Object power = readings.get("power");
                
                // Check for abnormal readings that might indicate tamper
                if (voltage != null && Double.parseDouble(voltage.toString()) < 100) {
                    tamperDetected = true;
                    tamperType = "VOLTAGE_TAMPER";
                    description = "Abnormally low voltage detected";
                } else if (current != null && Double.parseDouble(current.toString()) < 0) {
                    tamperDetected = true;
                    tamperType = "CURRENT_REVERSAL";
                    description = "Current reversal detected";
                } else if (power != null && Double.parseDouble(power.toString()) < 0) {
                    tamperDetected = true;
                    tamperType = "POWER_THEFT";
                    description = "Negative power consumption detected";
                }
            }
            
            // If tamper detected, create alert
            if (tamperDetected) {
                DeviceAlert alert = new DeviceAlert();
                alert.setDeviceId(deviceId);
                alert.setAlertType(tamperType);
                alert.setSeverity("HIGH");
                alert.setDescription(description);
                alert.setCreatedAt(LocalDateTime.now());
                alert.setResolved(false);
                
                deviceAlertRepository.save(alert);
                
                logger.warn("Tamper detected for device {}: {}", deviceId, description);
            }
            
            result.put("deviceId", deviceId);
            result.put("tamperDetected", tamperDetected);
            result.put("tamperType", tamperType);
            result.put("description", description);
            result.put("timestamp", LocalDateTime.now());
            
        } catch (Exception e) {
            logger.error("Error detecting tamper for device {}: {}", deviceId, e.getMessage());
            result.put("deviceId", deviceId);
            result.put("tamperDetected", false);
            result.put("error", e.getMessage());
            result.put("timestamp", LocalDateTime.now());
        }
        
        return result;
    }
    
    public List<DeviceAlert> getTamperAlerts(String deviceId) {
        logger.info("Getting tamper alerts for device: {}", deviceId);
        
        try {
            return deviceAlertRepository.findByDeviceIdAndCreatedAtAfter(
                deviceId, 
                LocalDateTime.now().minusDays(30)
            );
        } catch (Exception e) {
            logger.error("Error getting tamper alerts for device {}: {}", deviceId, e.getMessage());
            return List.of();
        }
    }
    
    public Map<String, Object> getTamperStatistics(String deviceId) {
        logger.info("Getting tamper statistics for device: {}", deviceId);
        
        Map<String, Object> stats = new HashMap<>();
        
        try {
            long totalAlerts = deviceAlertRepository.countByDeviceIdAndIsResolvedFalse(deviceId);
            List<DeviceAlert> recentAlerts = deviceAlertRepository.findByDeviceIdAndCreatedAtAfter(
                deviceId, 
                LocalDateTime.now().minusDays(7)
            );
            
            stats.put("deviceId", deviceId);
            stats.put("totalUnresolvedAlerts", totalAlerts);
            stats.put("recentAlertsCount", recentAlerts.size());
            stats.put("timestamp", LocalDateTime.now());
            
        } catch (Exception e) {
            logger.error("Error getting tamper statistics for device {}: {}", deviceId, e.getMessage());
            stats.put("deviceId", deviceId);
            stats.put("error", e.getMessage());
            stats.put("timestamp", LocalDateTime.now());
        }
        
        return stats;
    }
}