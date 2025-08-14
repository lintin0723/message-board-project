package com.example.message_board.Service.Impl;

import com.example.message_board.Dao.PostRepository;
import com.example.message_board.Dao.UserRepository;
import com.example.message_board.Entity.Post;
import com.example.message_board.Entity.User;
import com.example.message_board.Service.PostService;
import com.example.message_board.dto.PostDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public PostDTO createPost(Integer userId, String content) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        Post post = new Post();
        post.setUser(user);
        post.setContent(content);

        Post savedPost = postRepository.save(post);

        // Convert the saved entity to a DTO before returning
        return new PostDTO(savedPost);
    }

    @Override
    public List<PostDTO> findAllPosts() {
        // Fetch all posts and convert each to a PostDTO
        return postRepository.findAll().stream()
                .map(PostDTO::new)
                .collect(Collectors.toList());
    }
}
