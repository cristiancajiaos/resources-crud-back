package com.example.resourcescrudback.controller;

import com.example.resourcescrudback.entity.User;
import com.example.resourcescrudback.service.UserService;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("api/v1/resources/user")
public class UserController {

  @Autowired
  private UserService userService;

  @PostMapping
  public User createOrUpdateUser(@RequestBody User user) {
    return userService.createOrUpdateUser(user);
  }

  @GetMapping
  public List<User> getAllUsers() {
    return userService.getAllUsers();
  }

  @GetMapping("{id}")
  public Optional<User> getUserById(@PathVariable("id") Long id) {
    return userService.getUserById(id);
  }

  @DeleteMapping("{id}")
  public void deleteUserById(@PathVariable("id") Long id) {
    userService.deleteUserById(id);
  }
}
