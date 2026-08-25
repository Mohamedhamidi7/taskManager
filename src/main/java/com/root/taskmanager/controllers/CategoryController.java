package com.root.taskmanager.controllers;

import com.root.taskmanager.dtos.CategoryResponse;
import com.root.taskmanager.dtos.UpdateCategoryRequest;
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
}
