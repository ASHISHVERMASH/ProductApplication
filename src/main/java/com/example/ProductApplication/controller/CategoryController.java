package com.example.ProductApplication.controller;

import com.example.ProductApplication.dto.CategoryDTO;
import com.example.ProductApplication.exception.CategoryAlreadyExistException;
import com.example.ProductApplication.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(
        name = "Category Controller for CRUD Operation",
        description = "Using REST API perform  CRUD Operation in Category "
)

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor

public class CategoryController {
    private CategoryService categoryService;

    // create
    @Operation(
            summary = " REST API for create Category",
            description = "Using REST API for create Category "
    )
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<?> createCategory(@RequestBody CategoryDTO categoryDTO){

         CategoryDTO savedCategory = categoryService.createCategory(categoryDTO);
           return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
           // return new ResponseEntity<>(categoryService.createCategory(categoryDTO), HttpStatus.CREATED);
        }



    //get
    @Operation(
            summary = "Fetch All Category Using Rest Api"
    )
    @GetMapping
    public List<CategoryDTO> getAllCategories() {
       return categoryService.getAllCategories();
    }




    //Get Category  By id
    @Operation(
            summary = "Fetch Category Using Category id "
    )
    @GetMapping("/{id}")
    public CategoryDTO getCategoryById(@PathVariable Long id){
        return categoryService.getCategoryById(id);
    }



    //delete
    @Operation(
            summary = "Delete Category Using CategoryId "
    )
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id){
       return categoryService.deleteCategory(id);
    }
}
