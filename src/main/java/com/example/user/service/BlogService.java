package com.example.user.service;

import com.example.user.dtos.CommentDto;
import com.example.user.dtos.PostDto;
import com.example.user.dtos.TagDto;
import com.example.user.dtos.UserDto;
import com.example.user.entities.Comment;
import com.example.user.entities.Post;
import com.example.user.entities.Tag;
import com.example.user.entities.User;
import com.example.user.repositories.CommentRepository;
import com.example.user.repositories.PostRepository;
import com.example.user.repositories.TagRepository;
import com.example.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BlogService {
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    private final TagRepository tagRepository;

    public UserDto createUser(UserDto dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        User saved = userRepository.save(user);
        return toUserDTO(saved);
    }

    public PostDto createPost(Long userId, PostDto dto) {
        User user = userRepository.findById(userId).orElseThrow(()
                -> new RuntimeException("User not found " + userId));
        Post post = new Post();
        post.setAuthor(user);
        post.setContent(dto.getContent());
        post.setCreatedAt(LocalDateTime.now());
        post.setTitle(dto.getTitle());
        Post saved = postRepository.save(post);
        return toPostDTO(saved);
    }
    private UserDto toUserDTO(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        return dto;
    }
    public CommentDto addCommentToPost(Long postId, Long userId, CommentDto dto) {
        Post post = postRepository.findById(postId).orElseThrow(()
                -> new RuntimeException("Post not found " + postId));
        User author = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found : " + userId));
        Comment comment = new Comment();
        comment.setPost(post);
        comment.setContent(dto.getContent());
        comment.setCreatedAt(LocalDateTime.now());
        comment.setUser(author);
        Comment saved = commentRepository.save(comment);
        return toCommentDTO(saved);
    }

    public PostDto addTagToPost(Long postId, String tagName) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found : " + postId));

        Tag tag = tagRepository.findByName(tagName)
                .orElseGet(() -> {
                    Tag newTag = new Tag();
                    newTag.setName(tagName);
                    return tagRepository.save(newTag);
                });
        post.getTags().add(tag);
        return toPostDTO(postRepository.save(post));
    }

    public List<PostDto> getPostsByUser(Long userId) {
        List<Post> posts = postRepository.findAllByAuthorId(userId);
        return posts.stream().map(post ->
                toPostDTO(post)).collect(Collectors.toList());

    }

    public List<PostDto> getPostsByTag(String tagName) {
        return postRepository.findByTagName(tagName)
                .stream().map(post -> toPostDTO(post)).collect(Collectors.toList());

    }

    public PostDto toPostDTO(Post post) {
        PostDto dto = new PostDto();
        dto.setId(post.getId());
        dto.setContent(post.getContent());
        dto.setTitle(post.getTitle());
        dto.setCreatedAt(post.getCreatedAt());
        return dto;
    }

    public CommentDto toCommentDTO(Comment comment) {
        CommentDto dto = new CommentDto();
        dto.setContent(comment.getContent());
        dto.setCreatedAt(comment.getCreatedAt());
        dto.setAuthorUserName(comment.getUser().getUsername());
        return dto;
    }
public List<User> getUsers(){
        return userRepository.findAll();
}

}