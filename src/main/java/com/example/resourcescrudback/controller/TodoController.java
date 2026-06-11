package com.example.resourcescrudback.controller;

import com.example.resourcescrudback.entity.Todo;
import com.example.resourcescrudback.service.TodoService;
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
@RequestMapping("api/v1/resources/todo")
public class TodoController {

  @Autowired
  private TodoService todoService;

  @PostMapping
  public Todo createOrUpdateTodo(@RequestBody Todo todo) {
    return todoService.createOrUpdateTodo(todo);
  }

  @GetMapping
  public List<Todo> getAllTodos() {
    return todoService.getAllTodos();
  }

  @GetMapping("{id}")
  public Optional<Todo> getTodoById(@PathVariable("id") Long id) {
    return todoService.getTodoById(id);
  }

  @DeleteMapping("{id}")
  public void deleteTodoById(@PathVariable("id") Long id) {
    todoService.deleteTodoById(id);
  }
}
