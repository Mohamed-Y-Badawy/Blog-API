package net.javaguides.springboot.service;

import net.javaguides.springboot.entity.Post;
import net.javaguides.springboot.payload.PostDto;
import net.javaguides.springboot.payload.PostResponse;

import java.util.List;

public interface PostService {
    PostDto createPost(PostDto postDto);
    PostResponse getAllPosts(int pageNo, int pageSize,String sortBy,String sortDir);
    PostDto getPostById(long id);
    PostDto updatePost(PostDto postDto,long id);
    void deletePost(long id);
}
