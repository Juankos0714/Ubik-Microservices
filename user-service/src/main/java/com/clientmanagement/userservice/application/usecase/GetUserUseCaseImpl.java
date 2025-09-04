package com.clientmanagement.userservice.application.usecase;

import com.clientmanagement.userservice.domain.port.in.GetUserUseCase;
import com.clientmanagement.userservice.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class GetUserUseCaseImpl implements GetUserUseCase {
    
    private final UserRepository userRepository;

    public GetUserUseCaseImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Mono<UserResponse> getUser(UUID userId) {
        return userRepository.findById(userId)
            .map(user -> new UserResponse(
                user.getId().toString(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhoneNumber(),
                user.getAddress(),
                user.getStatus().name()
            ));
    }

    @Override
    public Mono<UserResponse> getUserByEmail(String email) {
        return userRepository.findByEmail(email)
            .map(user -> new UserResponse(
                user.getId().toString(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhoneNumber(),
                user.getAddress(),
                user.getStatus().name()
            ));
    }
}