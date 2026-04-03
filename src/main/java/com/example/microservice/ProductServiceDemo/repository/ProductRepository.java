package com.example.microservice.ProductServiceDemo.repository;

import com.example.microservice.ProductServiceDemo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,String> {
}
