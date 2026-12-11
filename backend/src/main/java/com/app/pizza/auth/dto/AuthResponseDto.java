package com.app.pizza.auth.dto;

public record AuthResponseDto(
        String accessToken,
        String refreshToken,
        String tokenType,
        String username,
        String role
) {
    public static AuthResponseDto of(String accessToken, String refreshToken, String username, String role) {
        return new AuthResponseDto(accessToken, refreshToken, "Bearer", username, role);
    }
}