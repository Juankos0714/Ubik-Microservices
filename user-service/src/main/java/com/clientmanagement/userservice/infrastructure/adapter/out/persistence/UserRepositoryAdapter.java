package com.clientmanagement.userservice.infrastructure.adapter.out.persistence;

import com.clientmanagement.userservice.domain.model.User;
import com.clientmanagement.userservice.domain.port.out.UserRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class UserRepositoryAdapter implements UserRepository {
    
    private final UserR2dbcRepository r2dbcRepository;

    public UserRepositoryAdapter(UserR2dbcRepository r2dbcRepository) {
        this.r2dbcRepository = r2dbcRepository;
    }

    @Override
    public Mono<User> save(User user) {
        UserEntity entity = UserMapper.toEntity(user);
        return r2dbcRepository.save(entity)
            .map(UserMapper::toDomain);
    }

    @Override
    public Mono<User> findById(UUID id) {
        return r2dbcRepository.findById(id)
            .map(UserMapper::toDomain);
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return r2dbcRepository.findByEmail(email)
            .map(UserMapper::toDomain);
    }

    @Override
    public Flux<User> findAll() {
        return r2dbcRepository.findAll()
            .map(UserMapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return r2dbcRepository.existsByEmail(email);
    }

    @Override
    public Mono<Void> deleteById(UUID id) {
        return r2dbcRepository.deleteById(id);
    }
}