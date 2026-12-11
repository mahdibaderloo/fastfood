package com.app.pizza.util;

import com.app.pizza.exception.auth.UnauthorizedException;
import org.springframework.stereotype.Component;

@Component
public class Utils {

    public String getTokenFromHeader (String header) {
        if (header == null || !header.startsWith("Bearer ")) {
            throw new UnauthorizedException("Token is expired");
        }

        String token = header.substring(7);
        if (token.isBlank()) {
            throw new UnauthorizedException("Token is expired");
        }

        return token;
    }

}
