package com.example.ProductApplication.controller;

import com.example.ProductApplication.dto.ProductDTO;
import com.example.ProductApplication.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(
        name = "Product Controller for CRUD Operation",
        description = "Using REST API perform  CRUD Operation in Product"
)
@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {

    private ProductService productService;

    //create
    @Operation(
            summary = " REST API for create Product",
            description = "Using REST API for create Product "
            )
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO) {
        ProductDTO createProduct = productService.createProduct(productDTO);
        return new ResponseEntity<>(createProduct, HttpStatus.CREATED);
    }



    //get product
    @Operation(
            summary = "Fetch ALl Product",
            description = "Fetch all product using REST API"
    )
    @GetMapping
    public List<ProductDTO> getAllProduct(){
      return   productService.getAllProduct();
    }



    // get by Id
    @Operation(
            summary = "Fetch Product By id ",
            description = "Fetch Product By id using REST API "
    )
    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }



    //update
    @Operation(
            summary = "Update Product Using REST API"
    )
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PutMapping("/{id}")
    public ProductDTO updateProduct(@PathVariable Long id , @RequestBody ProductDTO productDTO){
        return productService.updateProduct(id, productDTO);
    }



    // delete
    @Operation(
            summary = "Delete Product By  Id Using REST API ",
            description = "Delete Product Using REST API"
    )
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id){
      return   productService.deleteProduct(id);
    }
}