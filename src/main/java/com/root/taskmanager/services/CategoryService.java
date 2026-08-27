package com.root.taskmanager.services;

import com.root.taskmanager.dtos.CategoryResponse;
import com.root.taskmanager.dtos.CreateCategoryRequest;
import com.root.taskmanager.dtos.UpdateCategoryRequest;
import com.root.taskmanager.entities.Category;
import com.root.taskmanager.entities.Task;
import com.root.taskmanager.entities.User;
import com.root.taskmanager.repositories.CategoryRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> getCategories(User user) {
        return categoryRepository.findAllByUser(user).stream()
                .map(
                category -> CategoryResponse.builder()
                        .id(category.getId())
                        .name(category.getName())
                        .description(category.getDescription())
                        .color(category.getColor())
                        .build())
                .toList();
    }

    public boolean updateCategory(int id, @Valid UpdateCategoryRequest request, User user) {
        Optional<Category> categoryOptional = categoryRepository.findByIdAndUser(id, user);
        if (categoryOptional.isPresent()) {
            Category category = categoryOptional.get();
            category.setName(request.name());
            category.setDescription(request.description());
            category.setColor(request.color());
            categoryRepository.save(category);
            return true;
        }
        return false;
    }

    public boolean createCategory(CreateCategoryRequest request, User user) {
        Category category = Category.builder()
                .name(request.name())
                .description(request.description())
                .color(request.color())
                .build();
        categoryRepository.save(category);
        return true;
    }

    public boolean deleteCategory(int id, User user) {

        Optional<Category> optionalCategory =
                categoryRepository.findByIdAndUser(id, user);

        if (optionalCategory.isEmpty())
            return false;

        categoryRepository.delete(optionalCategory.get());

        return true;
    }
}
