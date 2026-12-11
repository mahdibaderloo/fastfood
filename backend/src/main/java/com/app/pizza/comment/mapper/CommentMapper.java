package com.app.pizza.comment.mapper;

import com.app.pizza.comment.dto.CommentResponseDto;
import com.app.pizza.comment.entity.Comment;
import com.app.pizza.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CommentMapper {

    private final UserMapper userMapper;

    public CommentResponseDto buildCommentResponse (Comment comment) {
        return CommentResponseDto.builder()
                .id(comment.getId())
                .text(comment.getText())
                .user(userMapper.buildUserResponse(comment.getUser()))
                .createdAt(comment.getCreatedAt())
                .updatedAt(comment.getUpdatedAt())
                .build();
    }

}
