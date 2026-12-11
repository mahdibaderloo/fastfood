package com.app.pizza.user.dto;

public record ChangePasswordRequestDto(
        String currentPassword,
        String newPassword
) {
}
