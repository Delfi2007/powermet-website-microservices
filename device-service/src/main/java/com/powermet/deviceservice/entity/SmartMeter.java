package com.powermet.deviceservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "smart_meters")
public class SmartMeter {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Column(unique = true, name = "device_id")
    private String deviceId; // ESP32 device ID
    
    @NotBlank
    @Column(unique = true, name = "serial_number")
    private String serialNumber; // Manual meter serial number (for matching)
    
    @NotBlank
    private String manufacturerSerialNumber; // Original manufacturer serial
    
    @NotBlank
    private String model;
    
    @NotBlank
    private String manufacturer;
    
    @NotNull
    private LocalDateTime manufacturingDate;
    
    @NotNull
    private LocalDateTime installationDate;
    
    @Enumerated(EnumType.STRING)
    private MeterStatus status = MeterStatus.ACTIVE;
    
    @Enumerated(EnumType.STRING)
    private MeterType meterType = MeterType.SINGLE_PHASE;
    
    // Location and Hierarchy
    @NotBlank
    private String customerName;
    
    @NotBlank
    private String customerAddress;
    
    @NotBlank
    private String city;
    
    @NotBlank
    private String state;
    
    @NotBlank
    private String pincode;
    
    @NotBlank
    private String discomRegion; // Distribution company region
    
    @NotBlank
    private String circle; // DISCOM circle
    
    @NotBlank
    private String division; // DISCOM division
    
    @NotBlank
    private String subdivision; // DISCOM subdivision
    
    private String feederName; // Distribution feeder
    
    private String transformerCode; // Distribution transformer
    
    // Technical Specifications
    private Double ratedVoltage;
    
    private Double ratedCurrent;
    
    private Double accuracyClass;
    
    private String communicationProtocol = "LoRa";
    
    private Double loraFrequency = 433.0; // MHz
    
    // Security and Tamper Detection
    @Column(name = "tamper_detected")
    private boolean tamperDetected = false;
    
    @Column(name = "last_tamper_alert")
    private LocalDateTime lastTamperAlert;
    
    @Column(name = "tamper_count")
    private Integer tamperCount = 0;
    
    private String encryptionKey; // For data encryption
    
    private String authenticationKey; // For device authentication
    
    // Operational Data
    @Column(name = "last_reading_time")
    private LocalDateTime lastReadingTime;
    
    @Column(name = "total_readings")
    private Long totalReadings = 0L;
    
    @Column(name = "last_maintenance")
    private LocalDateTime lastMaintenance;
    
    @Column(name = "next_maintenance")
    private LocalDateTime nextMaintenance;
    
    // Signal Quality
    private Integer lastRssi;
    
    private Double averageRssi;
    
    private Integer signalQualityRating; // 1-5 scale
    
    // Audit Fields
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();
    
    @Column(name = "created_by")
    private String createdBy;
    
    @Column(name = "updated_by")
    private String updatedBy;
    
    // Relationships for hierarchical organization
    @OneToMany(mappedBy = "smartMeter", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DeviceAlert> alerts = new ArrayList<>();
    
    // Constructors
    public SmartMeter() {}
    
    public SmartMeter(String deviceId, String serialNumber, String manufacturerSerialNumber,
                     String model, String manufacturer, String customerName, String customerAddress) {
        this.deviceId = deviceId;
        this.serialNumber = serialNumber;
        this.manufacturerSerialNumber = manufacturerSerialNumber;
        this.model = model;
        this.manufacturer = manufacturer;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.manufacturingDate = LocalDateTime.now();
        this.installationDate = LocalDateTime.now();
    }
    
    // Business Methods
    public void recordTamperEvent() {
        this.tamperDetected = true;
        this.lastTamperAlert = LocalDateTime.now();
        this.tamperCount++;
    }
    
    public void clearTamperAlert() {
        this.tamperDetected = false;
    }
    
    public void updateLastReading() {
        this.lastReadingTime = LocalDateTime.now();
        this.totalReadings++;
    }
    
    public void updateSignalQuality(Integer rssi) {
        this.lastRssi = rssi;
        // Calculate average RSSI (simplified)
        if (this.averageRssi == null) {
            this.averageRssi = rssi.doubleValue();
        } else {
            this.averageRssi = (this.averageRssi * 0.8) + (rssi * 0.2);
        }
        
        // Update signal quality rating
        if (rssi >= -70) {
            this.signalQualityRating = 5; // Excellent
        } else if (rssi >= -80) {
            this.signalQualityRating = 4; // Good
        } else if (rssi >= -90) {
            this.signalQualityRating = 3; // Fair
        } else if (rssi >= -100) {
            this.signalQualityRating = 2; // Poor
        } else {
            this.signalQualityRating = 1; // Very Poor
        }
    }
    
    public String getHierarchicalPath() {
        return String.format("%s/%s/%s/%s/%s", 
                discomRegion, circle, division, subdivision, deviceId);
    }
    
    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    
    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
    
    public String getManufacturerSerialNumber() { return manufacturerSerialNumber; }
    public void setManufacturerSerialNumber(String manufacturerSerialNumber) { this.manufacturerSerialNumber = manufacturerSerialNumber; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    
    public LocalDateTime getManufacturingDate() { return manufacturingDate; }
    public void setManufacturingDate(LocalDateTime manufacturingDate) { this.manufacturingDate = manufacturingDate; }
    
    public LocalDateTime getInstallationDate() { return installationDate; }
    public void setInstallationDate(LocalDateTime installationDate) { this.installationDate = installationDate; }
    
    public MeterStatus getStatus() { return status; }
    public void setStatus(MeterStatus status) { this.status = status; }
    
    public MeterType getMeterType() { return meterType; }
    public void setMeterType(MeterType meterType) { this.meterType = meterType; }
    
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    
    public String getCustomerAddress() { return customerAddress; }
    public void setCustomerAddress(String customerAddress) { this.customerAddress = customerAddress; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    
    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    
    public String getDiscomRegion() { return discomRegion; }
    public void setDiscomRegion(String discomRegion) { this.discomRegion = discomRegion; }
    
    public String getCircle() { return circle; }
    public void setCircle(String circle) { this.circle = circle; }
    
    public String getDivision() { return division; }
    public void setDivision(String division) { this.division = division; }
    
    public String getSubdivision() { return subdivision; }
    public void setSubdivision(String subdivision) { this.subdivision = subdivision; }
    
    public String getFeederName() { return feederName; }
    public void setFeederName(String feederName) { this.feederName = feederName; }
    
    public String getTransformerCode() { return transformerCode; }
    public void setTransformerCode(String transformerCode) { this.transformerCode = transformerCode; }
    
    public boolean isTamperDetected() { return tamperDetected; }
    public void setTamperDetected(boolean tamperDetected) { this.tamperDetected = tamperDetected; }
    
    public LocalDateTime getLastTamperAlert() { return lastTamperAlert; }
    public void setLastTamperAlert(LocalDateTime lastTamperAlert) { this.lastTamperAlert = lastTamperAlert; }
    
    public Integer getTamperCount() { return tamperCount; }
    public void setTamperCount(Integer tamperCount) { this.tamperCount = tamperCount; }
    
    public String getEncryptionKey() { return encryptionKey; }
    public void setEncryptionKey(String encryptionKey) { this.encryptionKey = encryptionKey; }
    
    public String getAuthenticationKey() { return authenticationKey; }
    public void setAuthenticationKey(String authenticationKey) { this.authenticationKey = authenticationKey; }
    
    public LocalDateTime getLastReadingTime() { return lastReadingTime; }
    public void setLastReadingTime(LocalDateTime lastReadingTime) { this.lastReadingTime = lastReadingTime; }
    
    public Long getTotalReadings() { return totalReadings; }
    public void setTotalReadings(Long totalReadings) { this.totalReadings = totalReadings; }
    
    public Integer getLastRssi() { return lastRssi; }
    public void setLastRssi(Integer lastRssi) { this.lastRssi = lastRssi; }
    
    public Double getAverageRssi() { return averageRssi; }
    public void setAverageRssi(Double averageRssi) { this.averageRssi = averageRssi; }
    
    public Integer getSignalQualityRating() { return signalQualityRating; }
    public void setSignalQualityRating(Integer signalQualityRating) { this.signalQualityRating = signalQualityRating; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    
    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }
    
    public List<DeviceAlert> getAlerts() { return alerts; }
    public void setAlerts(List<DeviceAlert> alerts) { this.alerts = alerts; }
}

enum MeterStatus {
    ACTIVE,
    INACTIVE,
    MAINTENANCE,
    FAULTY,
    TAMPERED,
    REMOVED
}

enum MeterType {
    SINGLE_PHASE,
    THREE_PHASE,
    CT_CONNECTED
}