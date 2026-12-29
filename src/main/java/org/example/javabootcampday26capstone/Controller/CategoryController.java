package org.example.javabootcampday26capstone.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javabootcampday26capstone.ApiResponse.ApiResponse;
import org.example.javabootcampday26capstone.Model.Category;
import org.example.javabootcampday26capstone.Service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor

public class CategoryController {
    private static final int COUNT = 10;

    private final CategoryService categoryService;


    @GetMapping("/get")
    public ResponseEntity<?> getCategory() {
        ArrayList<Category> categories = categoryService.getCategories();
        if (!categories.isEmpty()) {
            return ResponseEntity.status(200).body(categories);
        }
        return ResponseEntity.status(400).body(new ApiResponse("category list is empty"));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@Valid @RequestBody Category category, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponse("category added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable String id, @Valid @RequestBody Category category, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdate = categoryService.updateCategory(id, category);
        if (isUpdate) return ResponseEntity.status(200).body(new ApiResponse("category updated successfully"));
        else return ResponseEntity.status(400).body(new ApiResponse("category not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String id) {
        boolean isDeleted = categoryService.deleteCategory(id);
        if (isDeleted) return ResponseEntity.status(200).body(new ApiResponse("category deleted successfully"));
        return ResponseEntity.status(400).body(new ApiResponse("category not found"));
    }


}

