package com.app.pizza.user.controller;

import com.app.pizza.user.dto.ChangePasswordRequestDto;
import com.app.pizza.user.dto.UpdateUserRequestDto;
import com.app.pizza.user.dto.UserResponseDto;
import com.app.pizza.user.service.UserService;
import com.app.pizza.util.Utils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final Utils utils;

    @GetMapping
    public ResponseEntity<UserResponseDto> getUser (@RequestHeader("Authorization") String header) {
        String token = utils.getTokenFromHeader(header);
        return ResponseEntity.ok(userService.getUser(token));
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<UserResponseDto>> getAllUsers (Pageable pageable) {
        return ResponseEntity.ok(userService.getAllUsers(pageable));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserResponseDto> updateUser (
            @RequestHeader("Authorization") String header,
            @PathVariable Long userId,
            @RequestBody UpdateUserRequestDto request) {

        String token = utils.getTokenFromHeader(header);
        return ResponseEntity.ok(userService.updateUser(token, userId, request));
    }

    @PutMapping("/deactive/{userId}")
    public ResponseEntity<UserResponseDto> deActiveUser (@RequestHeader("Authorization") String header, @PathVariable Long userId) {
        String token = utils.getTokenFromHeader(header);
        return ResponseEntity.ok(userService.deActiveUser(token, userId));
    }

    @PutMapping("/change-password/{userId}")
    public ResponseEntity<UserResponseDto> changePassword (
            @RequestHeader("Authorization") String header,
            @PathVariable Long userId,
            @RequestBody ChangePasswordRequestDto request) {

        String token = utils.getTokenFromHeader(header);
        return ResponseEntity.ok(userService.changePassword(token, userId, request));
    }

}
