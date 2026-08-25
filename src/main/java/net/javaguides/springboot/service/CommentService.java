package net.javaguides.springboot.service;

import net.javaguides.springboot.payload.CommentDto;

import java.util.List;

public interface CommentService {
    CommentDto createComment(long postId,CommentDto commentDto);
    List<CommentDto> getCommentByPostId(long postId);
    CommentDto getCommentById(Long postId,Long commentId);
    CommentDto updateCommentById(Long postId,Long commentId,CommentDto commentRequest);
    void deleteComment(Long postId,Long commentId);
}
