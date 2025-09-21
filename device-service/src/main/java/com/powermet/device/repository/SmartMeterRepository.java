package com.powermet.device.repository;

import com.powermet.device.entity.SmartMeter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SmartMeterRepository extends JpaRepository<SmartMeter, String> {
    
    List<SmartMeter> findByLocationContainingIgnoreCase(String location);
    
    List<SmartMeter> findByStatus(String status);
    
    @Query("SELECT sm FROM SmartMeter sm WHERE sm.consumerId = :consumerId")
    List<SmartMeter> findByConsumerId(@Param("consumerId") String consumerId);
    
    Optional<SmartMeter> findByDeviceId(String deviceId);
    
    @Query("SELECT sm FROM SmartMeter sm WHERE sm.location LIKE %:location%")
    List<SmartMeter> findByLocationLike(@Param("location") String location);
    
    List<SmartMeter> findByStatusIn(List<String> statuses);
    
    long countByStatus(String status);
}