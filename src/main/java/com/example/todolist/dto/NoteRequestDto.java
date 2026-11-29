package com.example.todolist.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class NoteRequestDto {

    @NotBlank(message = "Title cannot be empty")
    @Size(max = 250, message = "Title must not exceed 250 characters")
    private String title;

    @NotBlank(message = "Content cannot be empty")
    @Size(max = 250, message = "Content must not exceed 250 characters")
    private String content;
}