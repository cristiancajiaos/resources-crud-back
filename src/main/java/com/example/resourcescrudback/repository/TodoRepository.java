package com.example.resourcescrudback.repository;

import com.example.resourcescrudback.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {

}
