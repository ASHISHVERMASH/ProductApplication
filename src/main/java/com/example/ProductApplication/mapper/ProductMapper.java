package com.example.ProductApplication.mapper;

import com.example.ProductApplication.dto.ProductDTO;
import com.example.ProductApplication.entity.Category;
import com.example.ProductApplication.entity.Product;
import com.example.ProductApplication.service.CategoryService;

public class ProductMapper {

    public static ProductDTO toProductDTO(Product product){
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId()
        );
    }

    //dto to entity
    public static Product toProductEntity(ProductDTO productDTO , Category category){
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);

        return product;

    }
}
