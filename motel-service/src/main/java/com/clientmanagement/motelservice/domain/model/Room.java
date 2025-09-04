package com.clientmanagement.motelservice.domain.model;

import com.clientmanagement.shared.common.BaseEntity;

import java.math.BigDecimal;
import java.util.UUID;

public class Room extends BaseEntity {
    private String roomNumber;
    private RoomType roomType;
    private RoomStatus status;
    private BigDecimal pricePerNight;
    private Integer maxOccupancy;
    private String description;
    private UUID motelId;

    public Room() {
        super();
        this.status = RoomStatus.AVAILABLE;
    }

    public Room(String roomNumber, RoomType roomType, BigDecimal pricePerNight, 
               Integer maxOccupancy, String description, UUID motelId) {
        this();
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.maxOccupancy = maxOccupancy;
        this.description = description;
        this.motelId = motelId;
    }

    public void updateDetails(RoomType roomType, BigDecimal pricePerNight, 
                             Integer maxOccupancy, String description) {
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.maxOccupancy = maxOccupancy;
        this.description = description;
        updateTimestamp();
    }

    public void changeStatus(RoomStatus status) {
        this.status = status;
        updateTimestamp();
    }

    // Getters and setters
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    
    public RoomType getRoomType() { return roomType; }
    public void setRoomType(RoomType roomType) { this.roomType = roomType; }
    
    public RoomStatus getStatus() { return status; }
    public void setStatus(RoomStatus status) { this.status = status; }
    
    public BigDecimal getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(BigDecimal pricePerNight) { this.pricePerNight = pricePerNight; }
    
    public Integer getMaxOccupancy() { return maxOccupancy; }
    public void setMaxOccupancy(Integer maxOccupancy) { this.maxOccupancy = maxOccupancy; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public UUID getMotelId() { return motelId; }
    public void setMotelId(UUID motelId) { this.motelId = motelId; }

    public enum RoomType {
        SINGLE, DOUBLE, SUITE, FAMILY
    }

    public enum RoomStatus {
        AVAILABLE, OCCUPIED, MAINTENANCE, OUT_OF_ORDER
    }
}