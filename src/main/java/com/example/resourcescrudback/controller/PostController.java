package com.example.resourcescrudback.controller;

import com.example.resourcescrudback.entity.Post;
import com.example.resourcescrudback.service.PostService;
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
@RequestMapping("api/v1/resources/post")
public class PostController {

  @Autowired
  private PostService postService;

  @PostMapping
  public Post createOrUpdatePost(@RequestBody Post post) {
    return postService.createOrUpdatePost(post);
  }

  @GetMapping
  public List<Post> getAllPosts() {
    return postService.getAllPosts();
  }

  @GetMapping("{id}")
  public Optional<Post> getPostById(@PathVariable("id") Long id) {
    return postService.getPostById(id);
  }

  @DeleteMapping("{id}")
  public void deletePostById(@PathVariable("id") Long id) {
    postService.deletePostById(id);
  }

}
