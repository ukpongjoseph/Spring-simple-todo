package dev.joseph.todo.controller;

import java.util.List;
// import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import dev.joseph.todo.repository.TodoRepository;
import jakarta.validation.Valid;
import dev.joseph.todo.model.*;

@RestController
@RequestMapping(value = "/api/todo")
public class TodoController {
    
    private final TodoRepository repository;

    public TodoController(TodoRepository repository){
        this.repository = repository;
    }

    @GetMapping("/onboarding")
    public String welcome(){
        return "Welcome to your favorite to do app";
    }

    @GetMapping("/all")
    public List<TodoModel> getAllTodo(){
        return repository.getAllTodo();
    }

    @PostMapping("/create")
    public void createTodo(@Valid @RequestBody TodoModel item){
        repository.createTodo(item);
    }

    @GetMapping("/{id}")
    public TodoModel getTodoById(@PathVariable Integer id){
        return repository.getTodoById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "content not found"));
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Integer id){
        return repository.deleteTodo(id);
    }

    @PutMapping("/update/{id}")
    public String updateTodo(@PathVariable Integer id, @Valid @RequestBody TodoModel item){
        return repository.updateTodoItem(id, item);
    }
}
