package com.example.resourcescrudback.service;

import com.example.resourcescrudback.entity.Post;
import com.example.resourcescrudback.repository.PostRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PostService {

  @Autowired
  private PostRepository postRepository;

  public Post createOrUpdatePost(Post post) {
    return postRepository.save(post);
  }

  public List<Post> getAllPosts() {
    return postRepository.findAll();
  }

  public Optional<Post> getPostById(Long id) {
    return postRepository.findById(id);
  }

  public void deletePostById(Long id) {
    postRepository.deleteById(id);
  }

}
