package com.powermet.analytics.dto;

import java.util.List;

public class LoadDistributionResponse {
    private List<LoadZone> loadZones;
    private double totalSystemLoad;
    private String distributionType;
    private double balancingError;
    
    public LoadDistributionResponse() {}
    
    public LoadDistributionResponse(List<LoadZone> loadZones, double totalSystemLoad,
                                   String distributionType, double balancingError) {
        this.loadZones = loadZones;
        this.totalSystemLoad = totalSystemLoad;
        this.distributionType = distributionType;
        this.balancingError = balancingError;
    }
    
    public List<LoadZone> getLoadZones() {
        return loadZones;
    }
    
    public void setLoadZones(List<LoadZone> loadZones) {
        this.loadZones = loadZones;
    }
    
    public double getTotalSystemLoad() {
        return totalSystemLoad;
    }
    
    public void setTotalSystemLoad(double totalSystemLoad) {
        this.totalSystemLoad = totalSystemLoad;
    }
    
    public String getDistributionType() {
        return distributionType;
    }
    
    public void setDistributionType(String distributionType) {
        this.distributionType = distributionType;
    }
    
    public double getBalancingError() {
        return balancingError;
    }
    
    public void setBalancingError(double balancingError) {
        this.balancingError = balancingError;
    }
    
    public static class LoadZone {
        private String zoneId;
        private String zoneName;
        private double currentLoad;
        private double maxCapacity;
        private double utilizationPercentage;
        private int consumerCount;
        private String priority;
        
        public LoadZone() {}
        
        public LoadZone(String zoneId, String zoneName, double currentLoad, double maxCapacity,
                       double utilizationPercentage, int consumerCount, String priority) {
            this.zoneId = zoneId;
            this.zoneName = zoneName;
            this.currentLoad = currentLoad;
            this.maxCapacity = maxCapacity;
            this.utilizationPercentage = utilizationPercentage;
            this.consumerCount = consumerCount;
            this.priority = priority;
        }
        
        public String getZoneId() {
            return zoneId;
        }
        
        public void setZoneId(String zoneId) {
            this.zoneId = zoneId;
        }
        
        public String getZoneName() {
            return zoneName;
        }
        
        public void setZoneName(String zoneName) {
            this.zoneName = zoneName;
        }
        
        public double getCurrentLoad() {
            return currentLoad;
        }
        
        public void setCurrentLoad(double currentLoad) {
            this.currentLoad = currentLoad;
        }
        
        public double getMaxCapacity() {
            return maxCapacity;
        }
        
        public void setMaxCapacity(double maxCapacity) {
            this.maxCapacity = maxCapacity;
        }
        
        public double getUtilizationPercentage() {
            return utilizationPercentage;
        }
        
        public void setUtilizationPercentage(double utilizationPercentage) {
            this.utilizationPercentage = utilizationPercentage;
        }
        
        public int getConsumerCount() {
            return consumerCount;
        }
        
        public void setConsumerCount(int consumerCount) {
            this.consumerCount = consumerCount;
        }
        
        public String getPriority() {
            return priority;
        }
        
        public void setPriority(String priority) {
            this.priority = priority;
        }
    }
}