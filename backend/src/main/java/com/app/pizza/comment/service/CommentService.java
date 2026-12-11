package com.app.pizza.comment.service;

import com.app.pizza.comment.dto.CommentRequestDto;
import com.app.pizza.comment.dto.CommentResponseDto;
import com.app.pizza.comment.entity.Comment;
import com.app.pizza.comment.mapper.CommentMapper;
import com.app.pizza.comment.repository.CommentRepository;
import com.app.pizza.exception.BadRequestException;
import com.app.pizza.exception.ResourceNotFoundException;
import com.app.pizza.exception.auth.UnauthorizedException;
import com.app.pizza.security.JwtService;
import com.app.pizza.user.entity.User;
import com.app.pizza.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final CommentMapper mapper;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Transactional(readOnly = true)
    public Page<CommentResponseDto> getAllComments(Pageable pageable) {
        Page<Comment> comments = commentRepository.findAllActive(pageable);

        if (!comments.hasContent()) {
            log.info("There is no comment");
            return Page.empty(pageable);
        }

        log.info("Get all comments");
        return comments.map(mapper::buildCommentResponse);
    }

    @Transactional
    public CommentResponseDto addComment(String token, Long productId, CommentRequestDto request) {
        String username = jwtService.extractUsername(token);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (request.text() == null || request.text().isBlank()) {
            throw new BadRequestException("Comment text cannot be empty");
        }

        // TODO --> When PRODUCT is ready, set product here:
        // Product product = productRepository.findById(productId)
        //         .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        // comment.setProduct(product);

        Comment comment = Comment.builder()
                .text(request.text().trim())
                .user(user)
//                .product(product)
                .build();

        commentRepository.save(comment);
        log.info("Comment added by user: {} for product: {}", username, productId);
        return mapper.buildCommentResponse(comment);
    }

    @Transactional
    public CommentResponseDto updateComment(String token, Long commentId, CommentRequestDto request) {
        String username = jwtService.extractUsername(token);
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));

        if (comment.getUser() == null || !comment.getUser().getUsername().equals(username)) {
            throw new UnauthorizedException("You are not allowed to update this comment");
        }

        if (comment.getDeletedAt() != null) {
            throw new BadRequestException("Cannot update a deleted comment");
        }

        if (request.text() == null || request.text().isBlank()) {
            throw new BadRequestException("Comment text cannot be empty");
        }

        comment.setText(request.text().trim());
        commentRepository.save(comment);

        log.info("Comment updated by user: {} with id: {}", username, commentId);
        return mapper.buildCommentResponse(comment);
    }

    @Transactional
    public CommentResponseDto deleteComment(String token, Long commentId) {
        String username = jwtService.extractUsername(token);
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));

        if (comment.getUser() == null || !comment.getUser().getUsername().equals(username)) {
            throw new UnauthorizedException("You are not allowed to delete this comment");
        }

        if (comment.getDeletedAt() != null) {
            throw new BadRequestException("Comment is already deleted");
        }

        comment.setDeletedAt(LocalDateTime.now());
        commentRepository.save(comment);

        log.info("Comment soft-deleted by user: {} with id: {}", username, commentId);
        return mapper.buildCommentResponse(comment);
    }
}