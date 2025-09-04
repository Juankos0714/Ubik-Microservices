package com.clientmanagement.userservice.infrastructure.adapter.out.messaging;

import com.clientmanagement.shared.event.DomainEvent;
import com.clientmanagement.shared.event.EventPublisher;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.reactive.ReactiveKafkaProducerTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class UserEventPublisher implements EventPublisher {
    
    private final ReactiveKafkaProducerTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private static final String USER_EVENTS_TOPIC = "user-events";

    public UserEventPublisher(ReactiveKafkaProducerTemplate<String, String> kafkaTemplate,
                             ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public Mono<Void> publish(DomainEvent event) {
        try {
            String eventJson = objectMapper.writeValueAsString(event);
            return kafkaTemplate.send(USER_EVENTS_TOPIC, event.getAggregateId(), eventJson)
                .then();
        } catch (JsonProcessingException e) {
            return Mono.error(e);
        }
    }
}