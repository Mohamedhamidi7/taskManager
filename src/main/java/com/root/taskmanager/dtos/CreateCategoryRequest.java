package com.root.taskmanager.dtos;

import jakarta.validation.constraints.NotBlank;

public record CreateCategoryRequest(
        @NotBlank String name,
        String description,
        String color
) {
}
