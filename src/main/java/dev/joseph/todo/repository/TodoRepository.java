package dev.joseph.todo.repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import dev.joseph.todo.model.*;
import jakarta.annotation.PostConstruct;

@Repository
public class TodoRepository {
    private List<TodoModel> todoList = new ArrayList<>();

    @PostConstruct
    public void init(){
        TodoModel item = new TodoModel(1, "Initial todo", "This is meant to initialize the to do app", Status.IN_PROGRESS, LocalDateTime.now(), null);
        todoList.add(item);
    }

    // Read all
    public List<TodoModel> getAllTodo(){
        return todoList;
    }

    // Create
    public void createTodo(TodoModel item){
        todoList.add(item);
    }

    // Read via id
    public Optional<TodoModel> getTodoById(Integer id){
        Optional<TodoModel> todoItem = todoList.stream().filter(item -> item.id().equals(id)).findFirst();
        return todoItem;
    }

    // delete via id
    public String deleteTodo(Integer id){
        boolean isDeleted = todoList.removeIf(item -> item.id().equals(id));
        if (isDeleted) {
            return "Todo Item deleted";
        }
        else{
            return "Item not found";
        }
    }

    // Update a todo Item via id
    public String updateTodoItem(Integer id , TodoModel todoContent){
        boolean isTodoItemFound = todoList.removeIf(item -> item.id().equals(id));
        if (isTodoItemFound) {
            todoList.add(todoContent);
            return "Todo Item updated";
        }else{
            return "Todo Item not found";
        }
    }

}
