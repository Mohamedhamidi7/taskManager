package com.root.taskmanager.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record CategoryResponse (
        @NotBlank String name,
        String description,
        String color
){
}
