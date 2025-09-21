package com.powermet.userservice.dto;

public class UserInfo {
    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private String role;
    private String meterSerialNumber;
    private String discomRegion;
    
    // Constructors
    public UserInfo() {}
    
    public UserInfo(Long id, String username, String email, String firstName, 
                   String lastName, String role, String meterSerialNumber, String discomRegion) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.meterSerialNumber = meterSerialNumber;
        this.discomRegion = discomRegion;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public String getMeterSerialNumber() { return meterSerialNumber; }
    public void setMeterSerialNumber(String meterSerialNumber) { this.meterSerialNumber = meterSerialNumber; }
    
    public String getDiscomRegion() { return discomRegion; }
    public void setDiscomRegion(String discomRegion) { this.discomRegion = discomRegion; }
}