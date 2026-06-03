package org.example.b3.controller;


import lombok.RequiredArgsConstructor;

import org.example.b3.entity.Product;
import org.example.b3.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    @PostMapping
    public Product save(
            @RequestBody Product product
    ) {

        return productRepository.save(product);
    }
}
