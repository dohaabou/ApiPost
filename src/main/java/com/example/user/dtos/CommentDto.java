package com.example.user.dtos;

import com.example.user.entities.Post;
import com.example.user.entities.User;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class CommentDto {
    private Long id;
    private String content;
    private LocalDateTime createdAt;

    private String authorUserName;
    private Long authorId;
}
