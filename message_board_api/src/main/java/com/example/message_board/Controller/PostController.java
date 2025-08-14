package com.example.message_board.Controller;

import com.example.message_board.dto.PostDTO;
import com.example.message_board.Service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class PostController {

    @Autowired
    private PostService postService;

    // This inner class is used to map the incoming JSON request body.
    public static class PostRequest {
        public Integer userId;
        public String content;
    }

    @PostMapping("/posts")
    public ResponseEntity<PostDTO> createPost(@RequestBody PostRequest postRequest) {
        // The service now returns a DTO, which is sent to the client.
        PostDTO newPost = postService.createPost(postRequest.userId, postRequest.content);
        return ResponseEntity.ok(newPost);
    }

    @GetMapping("/posts")
    public ResponseEntity<List<PostDTO>> getAllPosts() {
        // The service returns a list of DTOs, ensuring no sensitive data is exposed.
        List<PostDTO> posts = postService.findAllPosts();
        return ResponseEntity.ok(posts);
    }
}
