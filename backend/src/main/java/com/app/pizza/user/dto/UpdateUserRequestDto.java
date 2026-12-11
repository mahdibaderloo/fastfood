package com.app.pizza.user.dto;

public record UpdateUserRequestDto (
        String username,
        String avatar,
        String mobileNumber
) {
}
