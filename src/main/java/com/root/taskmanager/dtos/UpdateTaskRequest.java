package com.root.taskmanager.dtos;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record UpdateTaskRequest(
        @NotBlank String title,
        String description,
        List<String> categoriesNames
) {
}
