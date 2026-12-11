package com.app.pizza.comment.dto;

import lombok.Builder;

@Builder
public record CommentRequestDto (
        String text
) {
}
