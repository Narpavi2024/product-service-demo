package com.example.microservice.ProductServiceDemo.service;


import com.example.microservice.ProductServiceDemo.dto.ProductRequest;
import com.example.microservice.ProductServiceDemo.dto.ProductResponse;
import com.example.microservice.ProductServiceDemo.model.Product;
import com.example.microservice.ProductServiceDemo.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;


@Service
@Slf4j
public class ProducrService {

    private final ProductRepository productRepository;

    public ProducrService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void createProduct(ProductRequest productRequest) {
        Product product = Product.builder()
                .id(UUID.randomUUID().toString())
                .name(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price()).build();
        productRepository.save(product);
        log.info("Product {} created", product);
    }

    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream().map(this::maptoProductResponse).toList();
    }

    private ProductResponse maptoProductResponse(Product product) {

        return new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice());
    }
}
