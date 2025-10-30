package com.example.ProductApplication.service;

import com.example.ProductApplication.dto.ProductDTO;
import com.example.ProductApplication.entity.Category;
import com.example.ProductApplication.entity.Product;
import com.example.ProductApplication.exception.CategoryNotFoundException;
import com.example.ProductApplication.mapper.ProductMapper;
import com.example.ProductApplication.repository.CategoryRepository;
import com.example.ProductApplication.repository.ProductsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductsRepository productsRepository;
    private CategoryRepository categoryRepository;
// create
    public ProductDTO  createProduct(ProductDTO productDTO){
       Category category= categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category id: "
                        +productDTO.getCategoryId()+ " not found"));
        //Dto -> entity
      Product product =   ProductMapper.toProductEntity(productDTO , category);
      product = productsRepository.save(product);
      // entity to dto
        return ProductMapper.toProductDTO(product);
    }

    // get
    public List<ProductDTO> getAllProduct(){
       return productsRepository.findAll().stream().map(ProductMapper :: toProductDTO).toList();
    }

    // get by id
    public ProductDTO getProductById(Long id){
       Product product = productsRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Product is not found "));
      return ProductMapper.toProductDTO(product);
    }

    // update
    public ProductDTO updateProduct(Long id ,ProductDTO productDTO){
       Product product = productsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not found "));
       Category category =categoryRepository.findById(productDTO.getCategoryId())
               .orElseThrow(() -> new RuntimeException("Category not found"));
       product.setName(productDTO.getName());
       product.setDescription(productDTO.getDescription());
       product.setPrice(productDTO.getPrice());
       product.setCategory(category);
       productsRepository.save(product);
       return ProductMapper.toProductDTO(product);
    }

    // delete product
    public String deleteProduct(Long id ){
        productsRepository.deleteById(id);
        return "Product " +  id  + "delete Succesfully ";
    }
}
