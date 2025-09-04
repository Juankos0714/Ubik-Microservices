package com.clientmanagement.reservationservice.domain.model;

import com.clientmanagement.shared.common.BaseEntity;
import com.clientmanagement.reservationservice.domain.event.ReservationCreatedEvent;
import com.clientmanagement.reservationservice.domain.event.ReservationCancelledEvent;
import com.clientmanagement.shared.event.DomainEvent;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Reservation extends BaseEntity {
    private UUID userId;
    private UUID motelId;
    private UUID roomId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer guestCount;
    private BigDecimal totalAmount;
    private ReservationStatus status;
    private String notes;
    
    private List<DomainEvent> domainEvents = new ArrayList<>();

    public Reservation() {
        super();
        this.status = ReservationStatus.PENDING;
    }

    public Reservation(UUID userId, UUID motelId, UUID roomId, LocalDate checkInDate, 
                      LocalDate checkOutDate, Integer guestCount, BigDecimal totalAmount, String notes) {
        this();
        this.userId = userId;
        this.motelId = motelId;
        this.roomId = roomId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.guestCount = guestCount;
        this.totalAmount = totalAmount;
        this.notes = notes;
        
        this.domainEvents.add(new ReservationCreatedEvent(this.getId(), this));
    }

    public void confirm() {
        if (this.status != ReservationStatus.PENDING) {
            throw new IllegalStateException("Only pending reservations can be confirmed");
        }
        this.status = ReservationStatus.CONFIRMED;
        updateTimestamp();
    }

    public void cancel() {
        if (this.status == ReservationStatus.CANCELLED || this.status == ReservationStatus.COMPLETED) {
            throw new IllegalStateException("Cannot cancel reservation in current status: " + this.status);
        }
        this.status = ReservationStatus.CANCELLED;
        updateTimestamp();
        
        this.domainEvents.add(new ReservationCancelledEvent(this.getId(), this));
    }

    public List<DomainEvent> getDomainEvents() {
        return new ArrayList<>(domainEvents);
    }

    public void clearDomainEvents() {
        domainEvents.clear();
    }

    // Getters and setters
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    
    public UUID getMotelId() { return motelId; }
    public void setMotelId(UUID motelId) { this.motelId = motelId; }
    
    public UUID getRoomId() { return roomId; }
    public void setRoomId(UUID roomId) { this.roomId = roomId; }
    
    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }
    
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }
    
    public Integer getGuestCount() { return guestCount; }
    public void setGuestCount(Integer guestCount) { this.guestCount = guestCount; }
    
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public enum ReservationStatus {
        PENDING, CONFIRMED, CHECKED_IN, CHECKED_OUT, CANCELLED, COMPLETED
    }
}