package com.app.pizza.comment.dto;

import com.app.pizza.user.dto.UserResponseDto;
import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record CommentResponseDto (
        Long id,
        String text,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UserResponseDto user
){
}
