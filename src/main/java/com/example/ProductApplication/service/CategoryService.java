package com.example.ProductApplication.service;

import com.example.ProductApplication.dto.CategoryDTO;
import com.example.ProductApplication.entity.Category;
import com.example.ProductApplication.exception.CategoryAlreadyExistException;
import com.example.ProductApplication.mapper.CategoryMapper;
import com.example.ProductApplication.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor

public class CategoryService {

    private CategoryRepository categoryRepository;

    //create Category
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {

      Optional<Category> optionalCategory = categoryRepository.findByName(categoryDTO.getName());
      if(optionalCategory.isPresent()){
          throw  new CategoryAlreadyExistException("Category"
                  + categoryDTO.getName() +  " Already Exist");
      }
        Category category =CategoryMapper.toCategoryEntity(categoryDTO);
        category = categoryRepository.save(category);
      return   CategoryMapper.toCategoryDTO(category);
    }

    //get
    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream().map(CategoryMapper :: toCategoryDTO).toList();
    }

    //get by id
    public CategoryDTO getCategoryById(Long id){
       Category category= categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category is not found "));
      return CategoryMapper.toCategoryDTO(category);
    }

    // delete
    public String deleteCategory(Long id){
        categoryRepository.deleteById(id);
        return "Category Succesfully deleted";
    }
}
