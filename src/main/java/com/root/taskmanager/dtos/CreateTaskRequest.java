package com.root.taskmanager.dtos;

import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.Set;

public record CreateTaskRequest(
        @NotBlank String title,
        String description,
        List<String> categoriesNames
) {
}
