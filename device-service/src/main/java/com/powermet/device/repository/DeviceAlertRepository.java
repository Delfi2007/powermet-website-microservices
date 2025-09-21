package com.powermet.device.repository;

import com.powermet.device.entity.DeviceAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DeviceAlertRepository extends JpaRepository<DeviceAlert, Long> {
    
    List<DeviceAlert> findByDeviceId(String deviceId);
    
    List<DeviceAlert> findByAlertType(String alertType);
    
    List<DeviceAlert> findBySeverity(String severity);
    
    @Query("SELECT da FROM DeviceAlert da WHERE da.deviceId = :deviceId AND da.createdAt >= :fromDate")
    List<DeviceAlert> findByDeviceIdAndCreatedAtAfter(@Param("deviceId") String deviceId, @Param("fromDate") LocalDateTime fromDate);
    
    @Query("SELECT da FROM DeviceAlert da WHERE da.alertType = :alertType AND da.isResolved = false")
    List<DeviceAlert> findUnresolvedByAlertType(@Param("alertType") String alertType);
    
    List<DeviceAlert> findByIsResolvedFalse();
    
    long countByDeviceIdAndIsResolvedFalse(String deviceId);
    
    @Query("SELECT da FROM DeviceAlert da WHERE da.severity IN :severities ORDER BY da.createdAt DESC")
    List<DeviceAlert> findBySeverityInOrderByCreatedAtDesc(@Param("severities") List<String> severities);
}