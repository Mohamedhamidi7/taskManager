package com.root.taskmanager.services;

import com.root.taskmanager.entities.TaskManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskManager taskManager;
}
