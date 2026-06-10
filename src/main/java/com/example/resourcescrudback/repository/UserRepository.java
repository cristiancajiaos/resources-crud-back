package com.example.resourcescrudback.repository;

import com.example.resourcescrudback.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
