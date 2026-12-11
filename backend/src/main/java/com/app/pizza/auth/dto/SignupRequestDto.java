package com.app.pizza.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupRequestDto(
        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
        String username,

        @NotBlank(message = "Email is required")
        String mobileNumber,

        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 12, message = "Password must be between 8 and 12 characters")
        String password
) {
}