package com.app.pizza.user._enum;

import lombok.Getter;

@Getter
public enum UserRole {
    USER("کاربر"),
    ADMIN("مدیر");

    private final String persianName;

    UserRole(String persianName) {
        this.persianName = persianName;
    }
}
    
