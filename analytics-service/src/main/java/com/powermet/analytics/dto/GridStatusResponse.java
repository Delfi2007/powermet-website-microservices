package com.powermet.analytics.dto;

import java.util.List;

public class GridStatusResponse {
    private String gridHealth;
    private double totalLoad;
    private double availableCapacity;
    private double utilizationPercentage;
    private int totalSubstations;
    private int activeSubstations;
    private List<SubstationStatus> substationStatuses;
    
    public GridStatusResponse() {}
    
    public GridStatusResponse(String gridHealth, double totalLoad, double availableCapacity, 
                             double utilizationPercentage, int totalSubstations, int activeSubstations,
                             List<SubstationStatus> substationStatuses) {
        this.gridHealth = gridHealth;
        this.totalLoad = totalLoad;
        this.availableCapacity = availableCapacity;
        this.utilizationPercentage = utilizationPercentage;
        this.totalSubstations = totalSubstations;
        this.activeSubstations = activeSubstations;
        this.substationStatuses = substationStatuses;
    }
    
    public String getGridHealth() {
        return gridHealth;
    }
    
    public void setGridHealth(String gridHealth) {
        this.gridHealth = gridHealth;
    }
    
    public double getTotalLoad() {
        return totalLoad;
    }
    
    public void setTotalLoad(double totalLoad) {
        this.totalLoad = totalLoad;
    }
    
    public double getAvailableCapacity() {
        return availableCapacity;
    }
    
    public void setAvailableCapacity(double availableCapacity) {
        this.availableCapacity = availableCapacity;
    }
    
    public double getUtilizationPercentage() {
        return utilizationPercentage;
    }
    
    public void setUtilizationPercentage(double utilizationPercentage) {
        this.utilizationPercentage = utilizationPercentage;
    }
    
    public int getTotalSubstations() {
        return totalSubstations;
    }
    
    public void setTotalSubstations(int totalSubstations) {
        this.totalSubstations = totalSubstations;
    }
    
    public int getActiveSubstations() {
        return activeSubstations;
    }
    
    public void setActiveSubstations(int activeSubstations) {
        this.activeSubstations = activeSubstations;
    }
    
    public List<SubstationStatus> getSubstationStatuses() {
        return substationStatuses;
    }
    
    public void setSubstationStatuses(List<SubstationStatus> substationStatuses) {
        this.substationStatuses = substationStatuses;
    }
    
    public static class SubstationStatus {
        private String substationId;
        private String name;
        private String status;
        private double load;
        private double capacity;
        private double utilizationPercentage;
        
        public SubstationStatus() {}
        
        public SubstationStatus(String substationId, String name, String status, 
                               double load, double capacity, double utilizationPercentage) {
            this.substationId = substationId;
            this.name = name;
            this.status = status;
            this.load = load;
            this.capacity = capacity;
            this.utilizationPercentage = utilizationPercentage;
        }
        
        public String getSubstationId() {
            return substationId;
        }
        
        public void setSubstationId(String substationId) {
            this.substationId = substationId;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public String getStatus() {
            return status;
        }
        
        public void setStatus(String status) {
            this.status = status;
        }
        
        public double getLoad() {
            return load;
        }
        
        public void setLoad(double load) {
            this.load = load;
        }
        
        public double getCapacity() {
            return capacity;
        }
        
        public void setCapacity(double capacity) {
            this.capacity = capacity;
        }
        
        public double getUtilizationPercentage() {
            return utilizationPercentage;
        }
        
        public void setUtilizationPercentage(double utilizationPercentage) {
            this.utilizationPercentage = utilizationPercentage;
        }
    }
}