package com.example.user.repositories;

import com.example.user.entities.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TagRepository extends JpaRepository<Tag, Long>
{
    Optional<Tag> findByName(String name);
}
