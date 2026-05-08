package com.example.user.service;

import com.example.user.dtos.PostDto;
import com.example.user.dtos.TagDto;
import com.example.user.dtos.UserDto;
import com.example.user.entities.Post;
import com.example.user.entities.Tag;
import com.example.user.entities.User;
import com.example.user.repositories.PostRepository;
import com.example.user.repositories.TagRepository;
import com.example.user.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BlogServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    PostRepository postRepository;

    @Mock
    TagRepository tagRepository;

    @InjectMocks
    BlogService blogService;
    // déclaration des données
    private User user;
    private Post post;
    private UserDto userDto;      // ← DTO entrée
    private PostDto postDto;
    @BeforeEach
    void setUp(){
        user = new User();
        user.setId(1L);
        user.setUsername("doha");
        user.setEmail("doha@gmail.com");

        post = new Post();
        post.setId(1L);
        post.setTitle("title");
        post.setContent("content");
        post.setAuthor(user);
        post.setCreatedAt(LocalDateTime.now());

        // DTOs
        userDto = new UserDto();
        userDto.setUsername("doha");
        userDto.setEmail("doha@gmail.com");

        postDto = new PostDto();
        postDto.setTitle("title");
        postDto.setContent("content");

        // mocks communs

    }


    //Tu testes  → BlogService.createUser()
    @Test
    public void testCreateUser(){
        when(userRepository.save(any()))
                .thenReturn(user);
      //A1
        UserDto result = blogService.createUser(userDto);

        //A3
        assertEquals("doha",result.getUsername());
    }

    //createPost
    @Test
    public void testCreatePost(){
        when(userRepository.findById(any()))
                .thenReturn(Optional.of(user));
        when(postRepository.save(any()))
                .thenReturn(post);
        PostDto result = blogService.createPost(1L, postDto);

        assertEquals("title", result.getTitle());
    }
    @Test
    public void testCreatePost_userNotFound() {
when(userRepository.findById(any())).thenReturn(Optional.empty());

    assertThrows(RuntimeException.class,
            ()->{
        blogService.createPost(1l, postDto);
            });
    }
    @Test
    public void testAddTagToPost() {
        TagDto dto = new TagDto();
        dto.setName("tag1");
        Tag tg = new Tag();
        tg.setName("tag1");

        when(postRepository.findById(any())).thenReturn(Optional.of(post));
        when(tagRepository.findByName(any())).thenReturn(Optional.of(tg));
        when(postRepository.save(any())).thenReturn(post);
        // pas de tagRepository.save() ← tag existe déjà

        PostDto res = blogService.addTagToPost(1L,"tag1");

        assertNotNull(res);
        assertEquals("title", res.getTitle());
    }

}
