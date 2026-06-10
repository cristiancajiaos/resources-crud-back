package com.example.resourcescrudback.repository;

import com.example.resourcescrudback.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {

}
