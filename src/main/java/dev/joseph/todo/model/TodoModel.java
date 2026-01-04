package dev.joseph.todo.model;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

public record TodoModel(
    Integer id,
    @NotBlank
    String title,
    String description,
    Status todoStatus,
    LocalDateTime dateCreated,
    LocalDateTime dateUpdated
) {
    
}
