package com.example.ProductApplication.repository;

import com.example.ProductApplication.entity.Product;
import com.example.ProductApplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductsRepository  extends JpaRepository<Product , Long> {


}
