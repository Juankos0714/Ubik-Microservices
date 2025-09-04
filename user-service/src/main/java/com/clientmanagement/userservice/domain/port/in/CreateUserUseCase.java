package com.clientmanagement.userservice.domain.port.in;

import reactor.core.publisher.Mono;

public interface CreateUserUseCase {
    Mono<CreateUserResponse> createUser(CreateUserCommand command);

    record CreateUserCommand(
        String email,
        String firstName,
        String lastName,
        String password,
        String phoneNumber,
        String address
    ) {}

    record CreateUserResponse(
        String userId,
        String email,
        String firstName,
        String lastName
    ) {}
}