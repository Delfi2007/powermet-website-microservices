package com.powermet.analytics.dto;

import java.util.List;

public class DiscomOverviewResponse {
    private double totalEnergyConsumed;
    private double peakDemand;
    private int totalConsumers;
    private int activeMeters;
    private double loadFactor;
    private double transmissionLosses;
    private List<RegionConsumption> regionConsumption;
    
    public DiscomOverviewResponse() {}
    
    public DiscomOverviewResponse(double totalEnergyConsumed, double peakDemand, int totalConsumers, 
                                 int activeMeters, double loadFactor, double transmissionLosses, 
                                 List<RegionConsumption> regionConsumption) {
        this.totalEnergyConsumed = totalEnergyConsumed;
        this.peakDemand = peakDemand;
        this.totalConsumers = totalConsumers;
        this.activeMeters = activeMeters;
        this.loadFactor = loadFactor;
        this.transmissionLosses = transmissionLosses;
        this.regionConsumption = regionConsumption;
    }
    
    public double getTotalEnergyConsumed() {
        return totalEnergyConsumed;
    }
    
    public void setTotalEnergyConsumed(double totalEnergyConsumed) {
        this.totalEnergyConsumed = totalEnergyConsumed;
    }
    
    public double getPeakDemand() {
        return peakDemand;
    }
    
    public void setPeakDemand(double peakDemand) {
        this.peakDemand = peakDemand;
    }
    
    public int getTotalConsumers() {
        return totalConsumers;
    }
    
    public void setTotalConsumers(int totalConsumers) {
        this.totalConsumers = totalConsumers;
    }
    
    public int getActiveMeters() {
        return activeMeters;
    }
    
    public void setActiveMeters(int activeMeters) {
        this.activeMeters = activeMeters;
    }
    
    public double getLoadFactor() {
        return loadFactor;
    }
    
    public void setLoadFactor(double loadFactor) {
        this.loadFactor = loadFactor;
    }
    
    public double getTransmissionLosses() {
        return transmissionLosses;
    }
    
    public void setTransmissionLosses(double transmissionLosses) {
        this.transmissionLosses = transmissionLosses;
    }
    
    public List<RegionConsumption> getRegionConsumption() {
        return regionConsumption;
    }
    
    public void setRegionConsumption(List<RegionConsumption> regionConsumption) {
        this.regionConsumption = regionConsumption;
    }
    
    public static class RegionConsumption {
        private String region;
        private double consumption;
        private int consumers;
        
        public RegionConsumption() {}
        
        public RegionConsumption(String region, double consumption, int consumers) {
            this.region = region;
            this.consumption = consumption;
            this.consumers = consumers;
        }
        
        public String getRegion() {
            return region;
        }
        
        public void setRegion(String region) {
            this.region = region;
        }
        
        public double getConsumption() {
            return consumption;
        }
        
        public void setConsumption(double consumption) {
            this.consumption = consumption;
        }
        
        public int getConsumers() {
            return consumers;
        }
        
        public void setConsumers(int consumers) {
            this.consumers = consumers;
        }
    }
}