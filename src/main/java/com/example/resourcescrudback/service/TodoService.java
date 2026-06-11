package com.example.resourcescrudback.service;

import com.example.resourcescrudback.entity.Todo;
import com.example.resourcescrudback.repository.TodoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

  @Autowired
  private TodoRepository todoRepository;

  public Todo createOrUpdateTodo(Todo todo) {
    return todoRepository.save(todo);
  }

  public List<Todo> getAllTodos() {
    return todoRepository.findAll();
  }

  public Optional<Todo> getTodoById(Long id) {
    return todoRepository.findById(id);
  }

  public void deleteTodoById(Long id) {
    todoRepository.deleteById(id);
  }

}
