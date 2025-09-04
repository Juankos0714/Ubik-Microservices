package com.clientmanagement.userservice.domain.port.in;

import reactor.core.publisher.Mono;

import java.util.UUID;

public interface GetUserUseCase {
    Mono<UserResponse> getUser(UUID userId);
    Mono<UserResponse> getUserByEmail(String email);

    record UserResponse(
        String userId,
        String email,
        String firstName,
        String lastName,
        String phoneNumber,
        String address,
        String status
    ) {}
}