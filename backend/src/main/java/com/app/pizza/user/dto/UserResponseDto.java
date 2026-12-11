package com.app.pizza.user.dto;

import lombok.Builder;

@Builder
public record UserResponseDto(
        Long id,
        String username,
        String avatar,
        String role,
        String mobileNumber,
        boolean active
) {
}
