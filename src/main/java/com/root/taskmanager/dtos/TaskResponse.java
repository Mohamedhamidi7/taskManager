package com.root.taskmanager.dtos;

import java.util.List;

public record TaskResponse(
    int id,
    String title,
    String description,
    List<String> categories
) {
}
