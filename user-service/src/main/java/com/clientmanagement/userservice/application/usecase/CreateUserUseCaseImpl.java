package com.clientmanagement.userservice.application.usecase;

import com.clientmanagement.shared.event.EventPublisher;
import com.clientmanagement.shared.exception.DomainException;
import com.clientmanagement.userservice.domain.model.User;
import com.clientmanagement.userservice.domain.port.in.CreateUserUseCase;
import com.clientmanagement.userservice.domain.port.out.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class CreateUserUseCaseImpl implements CreateUserUseCase {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EventPublisher eventPublisher;

    public CreateUserUseCaseImpl(UserRepository userRepository, 
                                PasswordEncoder passwordEncoder,
                                EventPublisher eventPublisher) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Mono<CreateUserResponse> createUser(CreateUserCommand command) {
        return userRepository.existsByEmail(command.email())
            .flatMap(exists -> {
                if (exists) {
                    return Mono.error(new DomainException("USER_EXISTS", "User already exists with email: " + command.email()));
                }
                
                String hashedPassword = passwordEncoder.encode(command.password());
                User user = new User(command.email(), command.firstName(), command.lastName(), 
                                   hashedPassword, command.phoneNumber(), command.address());
                
                return userRepository.save(user)
                    .flatMap(savedUser -> {
                        return Mono.fromIterable(savedUser.getDomainEvents())
                            .flatMap(eventPublisher::publish)
                            .then(Mono.just(new CreateUserResponse(
                                savedUser.getId().toString(),
                                savedUser.getEmail(),
                                savedUser.getFirstName(),
                                savedUser.getLastName()
                            )));
                    });
            });
    }
}