package com.example.resourcescrudback.controller;

import com.example.resourcescrudback.entity.Post;
import com.example.resourcescrudback.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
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

}
