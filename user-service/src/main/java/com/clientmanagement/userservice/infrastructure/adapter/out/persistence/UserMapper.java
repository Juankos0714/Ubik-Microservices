package com.clientmanagement.userservice.infrastructure.adapter.out.persistence;

import com.clientmanagement.userservice.domain.model.User;

public class UserMapper {

    public static UserEntity toEntity(User user) {
        return new UserEntity(
            user.getId(),
            user.getEmail(),
            user.getFirstName(),
            user.getLastName(),
            user.getPasswordHash(),
            user.getStatus().name(),
            user.getPhoneNumber(),
            user.getAddress(),
            user.getCreatedAt(),
            user.getUpdatedAt(),
            user.getVersion()
        );
    }

    public static User toDomain(UserEntity entity) {
        User user = new User();
        user.setId(entity.getId());
        user.setEmail(entity.getEmail());
        user.setFirstName(entity.getFirstName());
        user.setLastName(entity.getLastName());
        user.setPasswordHash(entity.getPasswordHash());
        user.setStatus(User.UserStatus.valueOf(entity.getStatus()));
        user.setPhoneNumber(entity.getPhoneNumber());
        user.setAddress(entity.getAddress());
        user.setCreatedAt(entity.getCreatedAt());
        user.setUpdatedAt(entity.getUpdatedAt());
        user.setVersion(entity.getVersion());
        return user;
    }
}