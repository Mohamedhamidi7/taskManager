package com.root.taskmanager.dtos;

public record UpdateCategoryRequest (
        String name,
        String description,
        String color
){
}
