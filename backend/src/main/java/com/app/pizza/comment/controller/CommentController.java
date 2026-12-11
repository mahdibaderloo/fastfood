package com.app.pizza.comment.controller;

import com.app.pizza.comment.dto.CommentRequestDto;
import com.app.pizza.comment.dto.CommentResponseDto;
import com.app.pizza.comment.service.CommentService;
import com.app.pizza.util.Utils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final Utils utils;

    @PostMapping("/add/{productId}")
    public ResponseEntity<CommentResponseDto> addComment (
            @RequestHeader("Authorization") String header,
            @PathVariable Long productId,
            @RequestBody CommentRequestDto request) {

        String token = utils.getTokenFromHeader(header);
        CommentResponseDto response = commentService.addComment(token, productId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/update/{productId}")
    public ResponseEntity<CommentResponseDto> updateComment (
            @RequestHeader("Authorization") String header,
            @PathVariable Long productId,
            @RequestBody CommentRequestDto request) {

        String token = utils.getTokenFromHeader(header);
        return ResponseEntity.ok(commentService.updateComment(token, productId, request));
    }

    @PutMapping("/delete/{productId}")
    public ResponseEntity<CommentResponseDto> deleteComment (@RequestHeader("Authorization") String header, @PathVariable Long productId) {
        String token = utils.getTokenFromHeader(header);
        return ResponseEntity.ok(commentService.deleteComment(token, productId));
    }

}
