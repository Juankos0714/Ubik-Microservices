package com.clientmanagement.motelservice.domain.model;

import com.clientmanagement.shared.common.BaseEntity;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class Motel extends BaseEntity {
    private String name;
    private String description;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String phoneNumber;
    private String email;
    private MotelStatus status;
    private List<Room> rooms;
    private BigDecimal rating;
    private UUID ownerId;

    public Motel() {
        super();
        this.status = MotelStatus.ACTIVE;
        this.rating = BigDecimal.ZERO;
    }

    public Motel(String name, String description, String address, String city, 
                String state, String zipCode, String phoneNumber, String email, UUID ownerId) {
        this();
        this.name = name;
        this.description = description;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.ownerId = ownerId;
    }

    public void updateDetails(String name, String description, String phoneNumber, String email) {
        this.name = name;
        this.description = description;
        this.phoneNumber = phoneNumber;
        this.email = email;
        updateTimestamp();
    }

    public void changeStatus(MotelStatus status) {
        this.status = status;
        updateTimestamp();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    
    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public MotelStatus getStatus() { return status; }
    public void setStatus(MotelStatus status) { this.status = status; }
    
    public List<Room> getRooms() { return rooms; }
    public void setRooms(List<Room> rooms) { this.rooms = rooms; }
    
    public BigDecimal getRating() { return rating; }
    public void setRating(BigDecimal rating) { this.rating = rating; }
    
    public UUID getOwnerId() { return ownerId; }
    public void setOwnerId(UUID ownerId) { this.ownerId = ownerId; }

    public enum MotelStatus {
        ACTIVE, INACTIVE, MAINTENANCE
    }
}