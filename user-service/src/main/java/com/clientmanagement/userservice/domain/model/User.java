package com.clientmanagement.userservice.domain.model;

import com.clientmanagement.shared.common.BaseEntity;
import com.clientmanagement.userservice.domain.event.UserCreatedEvent;
import com.clientmanagement.userservice.domain.event.UserUpdatedEvent;
import com.clientmanagement.shared.event.DomainEvent;

import java.util.ArrayList;
import java.util.List;

public class User extends BaseEntity {
    private String email;
    private String firstName;
    private String lastName;
    private String passwordHash;
    private UserStatus status;
    private String phoneNumber;
    private String address;
    
    private List<DomainEvent> domainEvents = new ArrayList<>();

    public User() {
        super();
        this.status = UserStatus.ACTIVE;
    }

    public User(String email, String firstName, String lastName, String passwordHash, String phoneNumber, String address) {
        this();
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.passwordHash = passwordHash;
        this.phoneNumber = phoneNumber;
        this.address = address;
        
        this.domainEvents.add(new UserCreatedEvent(this.getId(), this));
    }

    public void updateProfile(String firstName, String lastName, String phoneNumber, String address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        updateTimestamp();
        
        this.domainEvents.add(new UserUpdatedEvent(this.getId(), this));
    }

    public void changeStatus(UserStatus status) {
        this.status = status;
        updateTimestamp();
    }

    public List<DomainEvent> getDomainEvents() {
        return new ArrayList<>(domainEvents);
    }

    public void clearDomainEvents() {
        domainEvents.clear();
    }

    // Getters and setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    
    public UserStatus getStatus() { return status; }
    public void setStatus(UserStatus status) { this.status = status; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public enum UserStatus {
        ACTIVE, INACTIVE, SUSPENDED
    }
}