package com.example.user.dtos;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostDto {
    private Long id;
    @NotBlank
    private String title;
    private String content;
    private LocalDateTime createdAt;


}
