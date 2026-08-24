package com.root.taskmanager.services;

import com.root.taskmanager.dtos.CreateTaskRequest;
import com.root.taskmanager.dtos.TaskResponse;
import com.root.taskmanager.dtos.UpdateTaskRequest;
import com.root.taskmanager.entities.Category;
import com.root.taskmanager.entities.Task;
import com.root.taskmanager.entities.User;
import com.root.taskmanager.repositories.CategoryRepository;
import com.root.taskmanager.repositories.TaskRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final CategoryRepository categoryRepository;

    private List<TaskResponse> tasksToTasksResponse(List<Task> taskList){
        return taskList.stream()
                .map(task -> new TaskResponse(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getCategories().stream()
                                .map(Category::getName)
                                .toList()
                ))
                .toList();
    }

    public List<TaskResponse> getTasks(User user){
        return tasksToTasksResponse(taskRepository.findAllByUser(user));
    }

    public List<TaskResponse> getTasks(User user, String category){
        return tasksToTasksResponse(taskRepository.findAllByUserAndCategories_Name(user, category));
    }

    private boolean allCategoriesExistsInUser(List<String> categories, User user){
        for (String category : categories)
            if (!categoryRepository.existsByNameAndUser(category, user))
                return false;
        return true;
    }

    private Set<Category> getTargetedCategories(List<String> categoriesNames, User user){
        return categoriesNames.stream()
                .map(categoryName -> categoryRepository
                        .findByNameAndUser(categoryName, user)
                        .orElseThrow())
                .collect(Collectors.toSet());
    }

    public boolean createTask(
            CreateTaskRequest request,
            User user
    ){
        if(!allCategoriesExistsInUser(request.categoriesNames(), user))
            return false;

        Set<Category> categories = getTargetedCategories(request.categoriesNames(), user);

        taskRepository.save(Task.builder()
                .title(request.title())
                .description(request.description())
                .user(user)
                .categories(categories)
                .build());
        return true;
    }

    public boolean updateTask(int id, UpdateTaskRequest request, User user) {
        Optional<Task> optionalTask =
                taskRepository.findByIdAndUser(id, user);

        if (optionalTask.isEmpty() || !allCategoriesExistsInUser(request.categoriesNames(), user))
            return false;

        Task task = optionalTask.get();

        Set<Category> categories =
                getTargetedCategories(request.categoriesNames(), user);

        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setCategories(categories);

        taskRepository.save(task);

        return true;
    }
    public boolean deleteTask(int id, User user) {

        Optional<Task> optionalTask =
                taskRepository.findByIdAndUser(id, user);

        if (optionalTask.isEmpty())
            return false;

        taskRepository.delete(optionalTask.get());

        return true;
    }

}
