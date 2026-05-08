package com.example.user.controller;

import com.example.user.dtos.CommentDto;
import com.example.user.dtos.PostDto;
import com.example.user.dtos.TagDto;
import com.example.user.dtos.UserDto;
import com.example.user.entities.User;
import com.example.user.service.BlogService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class BlogController {
    public final BlogService blogService;

    @PostMapping("users")
    public ResponseEntity<UserDto> addUser(@RequestBody @Valid UserDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(blogService.createUser(dto));
    }

    @PostMapping("users/{userId}/posts")
    public ResponseEntity<PostDto> addPostForUser(@PathVariable Long userId, @RequestBody @Valid PostDto dto) {
        return ResponseEntity.status(
                HttpStatus.CREATED
        ).body(blogService.createPost(userId, dto));
    }

    @PostMapping("posts/{postId}/comments")
    public ResponseEntity<CommentDto> addCommentToPost(@PathVariable Long postId, @RequestBody @Valid CommentDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(blogService.addCommentToPost(postId, dto.getAuthorId(), dto));
    }

    @PostMapping("posts/{postId}/tags")
    public ResponseEntity<PostDto> addTagToPost(@PathVariable Long postId, @RequestParam String tagName) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(blogService.addTagToPost(postId, tagName));
    }
    @GetMapping("users/{userId}/posts")
    public ResponseEntity<List<PostDto>> postsByUserId(@PathVariable Long userId){
        return ResponseEntity.ok(blogService.getPostsByUser(userId));
    }
    @GetMapping("posts")
    public ResponseEntity<List<PostDto>> postsByTag(@RequestParam String tag){
        return ResponseEntity.ok(blogService.getPostsByTag(tag));
    }
    @GetMapping("users")
    public ResponseEntity<List<User>> getUsers(){
        return ResponseEntity.ok(blogService.getUsers());

    }
}
