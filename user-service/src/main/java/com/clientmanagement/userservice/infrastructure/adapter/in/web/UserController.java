package com.clientmanagement.userservice.infrastructure.adapter.in.web;

import com.clientmanagement.userservice.domain.port.in.CreateUserUseCase;
import com.clientmanagement.userservice.domain.port.in.GetUserUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {
    
    private final CreateUserUseCase createUserUseCase;
    private final GetUserUseCase getUserUseCase;

    public UserController(CreateUserUseCase createUserUseCase, GetUserUseCase getUserUseCase) {
        this.createUserUseCase = createUserUseCase;
        this.getUserUseCase = getUserUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<CreateUserUseCase.CreateUserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        var command = new CreateUserUseCase.CreateUserCommand(
            request.email(),
            request.firstName(),
            request.lastName(),
            request.password(),
            request.phoneNumber(),
            request.address()
        );
        return createUserUseCase.createUser(command);
    }

    @GetMapping("/{userId}")
    public Mono<GetUserUseCase.UserResponse> getUser(@PathVariable UUID userId) {
        return getUserUseCase.getUser(userId);
    }

    @GetMapping("/by-email/{email}")
    public Mono<GetUserUseCase.UserResponse> getUserByEmail(@PathVariable String email) {
        return getUserUseCase.getUserByEmail(email);
    }

    record CreateUserRequest(
        String email,
        String firstName,
        String lastName,
        String password,
        String phoneNumber,
        String address
    ) {}
}