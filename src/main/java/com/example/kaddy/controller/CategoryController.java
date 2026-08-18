package com.example.kaddy.controller;

import com.example.kaddy.apiResponse.ResponseHandler;
import com.example.kaddy.dto.AccountDto;
import com.example.kaddy.dto.CategoryDto;
import com.example.kaddy.entity.Category;
import com.example.kaddy.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/accounts/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseHandler> addCategory(@RequestBody CategoryDto categoryDto){
        CategoryDto savedDto = categoryService.addCategory(categoryDto);
        return ResponseHandler.generateResponse("00", "Category added successfully",
                Map.of("category", savedDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseHandler> getCategoryById(@PathVariable("id") Long categoryById){
       CategoryDto categoryDto = categoryService.getCategoryById(categoryById);
       return ResponseHandler.generateResponse("00", "Category retrieved successfully",
               Map.of("category", categoryDto), HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseHandler> getAllCategories(){
        List<CategoryDto> dtos = categoryService.getAllCategories();
        return ResponseHandler.generateResponse("00", "Categories retrieved successfully",
                Map.of("categories", dtos), HttpStatus.OK);
    }


    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseHandler> updateCategory(@PathVariable Long id, @RequestBody CategoryDto categoryDto){
        CategoryDto updatedCategory = categoryService.updateCategory(id, categoryDto);
        return ResponseHandler.generateResponse("00", "Category updated successfully",
                Map.of("category", updatedCategory), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResponseHandler> deleteCategoryById(@PathVariable("id") Long id){
         categoryService.deleteCategoryById(id);
         return ResponseHandler.generateResponse("00", "Category deleted successfully",
                 Map.of("id", id), HttpStatus.OK);
    }
}
