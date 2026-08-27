package com.root.taskmanager.controllers;

import com.root.taskmanager.dtos.CategoryResponse;
import com.root.taskmanager.dtos.CreateCategoryRequest;
import com.root.taskmanager.dtos.UpdateCategoryRequest;
import com.root.taskmanager.entities.Category;
import com.root.taskmanager.entities.User;
import com.root.taskmanager.services.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponse> getCategories(Authentication authentication) {
        return categoryService.getCategories((User) authentication.getPrincipal());
    }

    @PostMapping("/new")
    public ResponseEntity<String> createCategory(
            @Valid @RequestBody CreateCategoryRequest request,
            Authentication authentication
    ){
        if (categoryService.createCategory(request, (User) authentication.getPrincipal()))
            return ResponseEntity.ok("Category is successfully created");
        return ResponseEntity.badRequest().body("Error creating category");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCategory(
            @PathVariable int id,
            @Valid @RequestBody UpdateCategoryRequest request,
            Authentication authentication
    ){
        if (categoryService.updateCategory(id, request, (User) authentication.getPrincipal()))
            return ResponseEntity.ok("Category is updated successfully");
        return ResponseEntity.badRequest().body("Update refused: check your fields");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(
            @PathVariable int id,
            Authentication authentication
    ) {
        if (categoryService.deleteCategory(
                id,
                (User) authentication.getPrincipal()
        )) {
            return ResponseEntity.ok("Category is deleted successfully");
        }

        return ResponseEntity.badRequest()
                .body("Category not found");
    }
}
