package com.clientmanagement.reservationservice.domain.event;

import com.clientmanagement.shared.event.DomainEvent;
import com.clientmanagement.reservationservice.domain.model.Reservation;

import java.time.LocalDateTime;
import java.util.UUID;

public record ReservationCreatedEvent(
    UUID eventId,
    String aggregateId,
    String eventType,
    LocalDateTime occurredOn,
    Reservation reservationData
) implements DomainEvent {

    public ReservationCreatedEvent(UUID aggregateId, Reservation reservation) {
        this(UUID.randomUUID(), aggregateId.toString(), "ReservationCreated", LocalDateTime.now(), reservation);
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
        return reservationData;
    }
}