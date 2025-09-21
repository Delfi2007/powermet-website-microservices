package com.powermet.analytics.dto.response;

import java.time.LocalDateTime;
import java.util.Map;

public class GridOverviewResponse {
    
    private String region;
    private Map<String, Object> gridStatus;
    private Double totalLoad;
    private Double peakDemand;
    private Integer activeDevices;
    private Integer totalDevices;
    private LocalDateTime timestamp;
    private Double totalCapacity;
    private Double currentLoad;
    private String status;

    public GridOverviewResponse() {}

    public String getRegion() { 
        return region; 
    }
    
    public void setRegion(String region) { 
        this.region = region; 
    }
    
    public Map<String, Object> getGridStatus() { 
        return gridStatus; 
    }
    
    public void setGridStatus(Map<String, Object> gridStatus) { 
        this.gridStatus = gridStatus; 
    }
    
    public Double getTotalLoad() { 
        return totalLoad; 
    }
    
    public void setTotalLoad(Double totalLoad) { 
        this.totalLoad = totalLoad; 
    }
    
    public Double getPeakDemand() { 
        return peakDemand; 
    }
    
    public void setPeakDemand(Double peakDemand) { 
        this.peakDemand = peakDemand; 
    }
    
    public Integer getActiveDevices() { 
        return activeDevices; 
    }
    
    public void setActiveDevices(Integer activeDevices) { 
        this.activeDevices = activeDevices; 
    }
    
    public Integer getTotalDevices() { 
        return totalDevices; 
    }
    
    public void setTotalDevices(Integer totalDevices) { 
        this.totalDevices = totalDevices; 
    }
    
    public LocalDateTime getTimestamp() { 
        return timestamp; 
    }
    
    public void setTimestamp(LocalDateTime timestamp) { 
        this.timestamp = timestamp; 
    }
    
    public Double getTotalCapacity() { 
        return totalCapacity; 
    }
    
    public void setTotalCapacity(Double totalCapacity) { 
        this.totalCapacity = totalCapacity; 
    }
    
    public Double getCurrentLoad() { 
        return currentLoad; 
    }
    
    public void setCurrentLoad(Double currentLoad) { 
        this.currentLoad = currentLoad; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
}