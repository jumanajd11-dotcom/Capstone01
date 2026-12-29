package com.example.Capstone01.Controller;

import com.example.Capstone01.Api.ApiResponse;
import com.example.Capstone01.Model.Category;
import com.example.Capstone01.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

   private final CategoryService categoryService;

   //point 1: Get
    @GetMapping("/get")
    public ResponseEntity<?> getCategory(){
        return ResponseEntity.status(200).body(categoryService.getCategory());
    }

    //point 2: Add
    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponse("added category successfully"));
    }

    //point 3: Update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable String id, @RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(categoryService.updateCategory(id, category)){
            return ResponseEntity.status(200).body(new ApiResponse("updated category successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("category id not found"));
    }

    //point 4: Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String id){
        if(categoryService.deleteCategory(id)){
            return ResponseEntity.status(200).body(new ApiResponse("deleted category successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("category id not found"));
    }
}
