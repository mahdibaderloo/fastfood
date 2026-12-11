package com.app.pizza.user.mapper;

import com.app.pizza.user.dto.UserResponseDto;
import com.app.pizza.user.entity.User;
import org.springframework.stereotype.Service;

@Service
public class UserMapper {

    public UserResponseDto buildUserResponse (User user) {
        return UserResponseDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .mobileNumber(user.getMobileNumber())
                .avatar(user.getAvatar())
                .role(user.getRole().name())
                .active(user.isActive())
                .build();
    }

}
