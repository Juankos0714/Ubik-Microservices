package com.clientmanagement.shared.event;

import java.time.LocalDateTime;
import java.util.UUID;

public interface DomainEvent {
    UUID getEventId();
    String getAggregateId();
    String getEventType();
    LocalDateTime getOccurredOn();
    Object getData();
}