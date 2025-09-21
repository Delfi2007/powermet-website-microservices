package com.powermet.analytics.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class DeviceHierarchyResponse {
    
    private String region;
    private String circle;
    private String division;
    private String subdivision;
    private List<Map<String, Object>> devices;
    private Map<String, Object> hierarchyStats;
    private String hierarchyStructure;
    private LocalDateTime timestamp;

    public DeviceHierarchyResponse() {}

    public String getRegion() { 
        return region; 
    }
    
    public void setRegion(String region) { 
        this.region = region; 
    }
    
    public String getCircle() { 
        return circle; 
    }
    
    public void setCircle(String circle) { 
        this.circle = circle; 
    }
    
    public String getDivision() { 
        return division; 
    }
    
    public void setDivision(String division) { 
        this.division = division; 
    }
    
    public String getSubdivision() { 
        return subdivision; 
    }
    
    public void setSubdivision(String subdivision) { 
        this.subdivision = subdivision; 
    }
    
    public List<Map<String, Object>> getDevices() { 
        return devices; 
    }
    
    public void setDevices(List<Map<String, Object>> devices) { 
        this.devices = devices; 
    }
    
    public void setDeviceIds(List<String> deviceList) { 
        this.devices = deviceList.stream()
            .map(id -> Map.<String, Object>of("id", id))
            .collect(java.util.stream.Collectors.toList());
    }
    
    public Map<String, Object> getHierarchyStats() { 
        return hierarchyStats; 
    }
    
    public void setHierarchyStats(Map<String, Object> hierarchyStats) { 
        this.hierarchyStats = hierarchyStats; 
    }
    
    public String getHierarchyStructure() { 
        return hierarchyStructure; 
    }
    
    public void setHierarchyStructure(String hierarchyStructure) { 
        this.hierarchyStructure = hierarchyStructure; 
    }
    
    public LocalDateTime getTimestamp() { 
        return timestamp; 
    }
    
    public void setTimestamp(LocalDateTime timestamp) { 
        this.timestamp = timestamp; 
    }
}