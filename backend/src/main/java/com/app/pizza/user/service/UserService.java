package com.app.pizza.user.service;

import com.app.pizza.security.JwtService;
import com.app.pizza.user.dto.ChangePasswordRequestDto;
import com.app.pizza.user.dto.UpdateUserRequestDto;
import com.app.pizza.user.dto.UserResponseDto;
import com.app.pizza.user.entity.User;
import com.app.pizza.user.mapper.UserMapper;
import com.app.pizza.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final UserMapper mapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDto getUser(String token) {
        String username = jwtService.extractUsername(token);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        log.info("Get user by username: {}", username);
        return mapper.buildUserResponse(user);
    }

    public Page<UserResponseDto> getAllUsers(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);

        if (!users.hasContent()) {
            log.info("There is no user");
            return Page.empty(pageable);
        }

        log.info("Get all users");
        return users.map(mapper::buildUserResponse);
    }

    @Transactional
    public UserResponseDto updateUser(String token, Long userId, UpdateUserRequestDto request) {
        String username = jwtService.extractUsername(token);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (request.mobileNumber() != null && !request.mobileNumber().equals(user.getMobileNumber())) {
            if (userRepository.existsByMobileNumber(request.mobileNumber())) {
                throw new IllegalArgumentException("Mobile number is already registered");
            }
            user.setMobileNumber(request.mobileNumber());
        }

        if (request.username() != null && !request.username().equals(user.getUsername())) {
            if (userRepository.existsByUsername(request.username())) {
                throw new IllegalArgumentException("Username is already registered");
            }
            user.setUsername(request.username());
        }

        if (request.avatar() != null) {
            user.setAvatar(request.avatar());
        }

        userRepository.save(user);

        log.info("Updated user with id: {}", userId);
        return mapper.buildUserResponse(user);
    }

    @Transactional
    public UserResponseDto deActiveUser(String token, Long userId) {
        jwtService.isTokenExpired(token);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        user.setActive(false);
        userRepository.save(user);

        log.info("Deactivated user with id: {}", userId);
        return mapper.buildUserResponse(user);
    }

    @Transactional
    public UserResponseDto changePassword(String token, Long userId, ChangePasswordRequestDto request) {
        jwtService.isTokenExpired(token);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.currentPassword(), user.getPassword())) {
            throw new BadCredentialsException("Current password is incorrect");
        }

        if (passwordEncoder.matches(request.newPassword(), user.getPassword())) {
            throw new IllegalArgumentException("New password must be different from current password");
        }

        user.setPassword(passwordEncoder.encode(request.newPassword()));
        userRepository.save(user);

        log.info("Password changed for user with id: {}", userId);
        return mapper.buildUserResponse(user);
    }
}