package com.root.taskmanager.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record CategoryResponse (
        int id,
        @NotBlank String name,
        String description,
        String color
){
}
