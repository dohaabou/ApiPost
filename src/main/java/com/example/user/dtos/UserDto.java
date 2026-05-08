package com.example.user.dtos;

import com.example.user.entities.Post;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;
@Data
public class UserDto {
    private Long id;
    @NotBlank
    private String username;
    @NotBlank
    private String email;

    private String authorUserName;
    private List<String> tagsName;

}
