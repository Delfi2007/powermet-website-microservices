package com.powermet.device.service;

import com.powermet.device.entity.SmartMeter;
import com.powermet.device.entity.DeviceAlert;
import com.powermet.device.repository.SmartMeterRepository;
import com.powermet.device.repository.DeviceAlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

@Service
public class DeviceService {
    
    private static final Logger logger = LoggerFactory.getLogger(DeviceService.class);
    
    @Autowired
    private SmartMeterRepository smartMeterRepository;
    
    @Autowired
    private DeviceAlertRepository deviceAlertRepository;
    
    @Autowired
    private TamperDetectionService tamperDetectionService;
    
    public List<SmartMeter> getAllDevices() {
        logger.info("Getting all devices");
        return smartMeterRepository.findAll();
    }
    
    public Optional<SmartMeter> getDeviceById(String deviceId) {
        logger.info("Getting device by ID: {}", deviceId);
        return smartMeterRepository.findByDeviceId(deviceId);
    }
    
    public List<SmartMeter> getDevicesByLocation(String location) {
        logger.info("Getting devices by location: {}", location);
        return smartMeterRepository.findByLocationContainingIgnoreCase(location);
    }
    
    public List<SmartMeter> getDevicesByConsumer(String consumerId) {
        logger.info("Getting devices by consumer: {}", consumerId);
        return smartMeterRepository.findByConsumerId(consumerId);
    }
    
    public SmartMeter registerDevice(SmartMeter smartMeter) {
        logger.info("Registering new device: {}", smartMeter.getDeviceId());
        smartMeter.setCreatedAt(LocalDateTime.now());
        smartMeter.setUpdatedAt(LocalDateTime.now());
        return smartMeterRepository.save(smartMeter);
    }
    
    public SmartMeter updateDevice(String deviceId, SmartMeter deviceUpdate) {
        logger.info("Updating device: {}", deviceId);
        
        Optional<SmartMeter> existingDevice = smartMeterRepository.findByDeviceId(deviceId);
        if (existingDevice.isPresent()) {
            SmartMeter device = existingDevice.get();
            
            if (deviceUpdate.getLocation() != null) {
                device.setLocation(deviceUpdate.getLocation());
            }
            if (deviceUpdate.getStatus() != null) {
                device.setStatus(deviceUpdate.getStatus());
            }
            if (deviceUpdate.getConsumerId() != null) {
                device.setConsumerId(deviceUpdate.getConsumerId());
            }
            if (deviceUpdate.getMeterType() != null) {
                device.setMeterType(deviceUpdate.getMeterType());
            }
            if (deviceUpdate.getFirmwareVersion() != null) {
                device.setFirmwareVersion(deviceUpdate.getFirmwareVersion());
            }
            
            device.setUpdatedAt(LocalDateTime.now());
            return smartMeterRepository.save(device);
        }
        
        throw new RuntimeException("Device not found: " + deviceId);
    }
    
    public void deleteDevice(String deviceId) {
        logger.info("Deleting device: {}", deviceId);
        smartMeterRepository.deleteById(deviceId);
    }
    
    public Map<String, Object> getDeviceStatus(String deviceId) {
        logger.info("Getting device status: {}", deviceId);
        
        Map<String, Object> status = new HashMap<>();
        
        Optional<SmartMeter> device = smartMeterRepository.findByDeviceId(deviceId);
        if (device.isPresent()) {
            SmartMeter meter = device.get();
            status.put("deviceId", meter.getDeviceId());
            status.put("status", meter.getStatus());
            status.put("lastReading", meter.getLastReadingValue());
            status.put("lastReadingTime", meter.getLastReadingTime());
            status.put("location", meter.getLocation());
            
            // Get recent alerts
            long unresolvedAlerts = deviceAlertRepository.countByDeviceIdAndIsResolvedFalse(deviceId);
            status.put("unresolvedAlerts", unresolvedAlerts);
            
        } else {
            status.put("deviceId", deviceId);
            status.put("status", "NOT_FOUND");
        }
        
        return status;
    }
    
    public List<DeviceAlert> getDeviceAlerts(String deviceId) {
        logger.info("Getting alerts for device: {}", deviceId);
        return deviceAlertRepository.findByDeviceId(deviceId);
    }
    
    public Map<String, Object> performTamperDetection(String deviceId, Map<String, Object> readings) {
        logger.info("Performing tamper detection for device: {}", deviceId);
        return tamperDetectionService.detectTamper(deviceId, readings);
    }
    
    public Map<String, Object> getDeviceStatistics() {
        logger.info("Getting device statistics");
        
        Map<String, Object> stats = new HashMap<>();
        
        long totalDevices = smartMeterRepository.count();
        long activeDevices = smartMeterRepository.countByStatus("ACTIVE");
        long inactiveDevices = smartMeterRepository.countByStatus("INACTIVE");
        long totalAlerts = deviceAlertRepository.count();
        long unresolvedAlerts = deviceAlertRepository.findByIsResolvedFalse().size();
        
        stats.put("totalDevices", totalDevices);
        stats.put("activeDevices", activeDevices);
        stats.put("inactiveDevices", inactiveDevices);
        stats.put("totalAlerts", totalAlerts);
        stats.put("unresolvedAlerts", unresolvedAlerts);
        stats.put("timestamp", LocalDateTime.now());
        
        return stats;
    }
}