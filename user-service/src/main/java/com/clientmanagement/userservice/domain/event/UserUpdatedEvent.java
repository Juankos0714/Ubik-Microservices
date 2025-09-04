package com.clientmanagement.userservice.domain.event;

import com.clientmanagement.shared.event.DomainEvent;
import com.clientmanagement.userservice.domain.model.User;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserUpdatedEvent(
    UUID eventId,
    String aggregateId,
    String eventType,
    LocalDateTime occurredOn,
    User userData
) implements DomainEvent {

    public UserUpdatedEvent(UUID aggregateId, User user) {
        this(UUID.randomUUID(), aggregateId.toString(), "UserUpdated", LocalDateTime.now(), user);
    }

    @Override
    public UUID getEventId() {
        return eventId;
    }

    @Override
    public String getAggregateId() {
        return aggregateId;
    }

    @Override
    public String getEventType() {
        return eventType;
    }

    @Override
    public LocalDateTime getOccurredOn() {
        return occurredOn;
    }

    @Override
    public Object getData() {
        return userData;
    }
}