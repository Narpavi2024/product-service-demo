package com.example.microservice.ProductServiceDemo.Controller;


import com.example.microservice.ProductServiceDemo.dto.ProductRequest;
import com.example.microservice.ProductServiceDemo.dto.ProductResponse;
import com.example.microservice.ProductServiceDemo.service.ProducrService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProducrService producrService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createProduct(@RequestBody ProductRequest productRequest){
        producrService.createProduct(productRequest);
    }


    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> getAllProducts(){
      return producrService.getAllProducts();
    }
}
