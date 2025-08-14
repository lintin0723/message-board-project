package com.example.message_board.Service;

import com.example.message_board.dto.PostDTO;

import java.util.List;

public interface PostService {

    /**
     * Creates a new post and returns it as a DTO.
     */
    PostDTO createPost(Integer userId, String content);

    /**
     * Retrieves all posts and returns them as a list of DTOs.
     */
    List<PostDTO> findAllPosts();
}
