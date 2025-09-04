package com.clientmanagement.userservice.domain.port.out;

import com.clientmanagement.userservice.domain.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface UserRepository {
    Mono<User> save(User user);
    Mono<User> findById(UUID id);
    Mono<User> findByEmail(String email);
    Flux<User> findAll();
    Mono<Boolean> existsByEmail(String email);
    Mono<Void> deleteById(UUID id);
}