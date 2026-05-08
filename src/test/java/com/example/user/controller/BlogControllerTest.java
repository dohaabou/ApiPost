package com.example.user.controller;

import com.example.user.dtos.PostDto;
import com.example.user.dtos.UserDto;
import com.example.user.sec.security.JwtUil;
import com.example.user.sec.security.UserDetailsServiceImpl;
import com.example.user.service.BlogService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


@WebMvcTest(BlogController.class)
@AutoConfigureMockMvc(addFilters = false)
public class BlogControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    BlogService blogService;

    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    JwtUil jwtUil;


    // TODO 1 : tester POST /api/users → 201 Created

    @Test
    public void testAddPost() throws Exception {

        UserDto dto = new UserDto();
        dto.setUsername("doha");
        dto.setEmail("doha@gmail.comm");

        UserDto response = new UserDto();
        response.setId(1L);
        response.setUsername("doha");
        response.setEmail("doha@gmail.comm");

        when(blogService.createUser(any())).thenReturn(response);
        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("doha"));

    }

    // envoie un username vide
// @Valid doit rejeter la requête avec 400
    @Test
    public void testAddUser_invalidUsername() throws Exception {
        // TODO : envoie { "username": "", "email": "doha@gmail.com" }
        UserDto dto = new UserDto();
        dto.setUsername("");
        dto.setEmail("doha@gmail.com");

        UserDto res = new UserDto();
        res.setId(1L);
        res.setUsername("");
        res.setEmail("doha@gmail.com");

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());

    }

    @Test
    public void testGetPostsByUser() throws Exception {
        // TODO
        PostDto dto = new PostDto();
        dto.setTitle("title1");
        dto.setContent("content1");
        dto.setCreatedAt(LocalDateTime.now());

        when(blogService.getPostsByUser(any())).thenReturn(List.of(dto));
        mockMvc.perform(get("/api/users/{userId}/posts", 1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("title1"));

    }

}