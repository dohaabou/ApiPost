package com.example.user.repositories;

import com.example.user.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long>
{
    List<Post> findAllByAuthorId(Long id);
    @Query("SELECT p from Post p JOIN p.tags t WHERE t.name = :name")
    List<Post> findByTagName(@Param("name")String name);
}
