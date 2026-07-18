package com.example.productcatalog.controller;

import com.example.productcatalog.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final List<Product> products = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public ProductController() {
        products.add(new Product(nextId.getAndIncrement(), "Laptop", 999.99));
        products.add(new Product(nextId.getAndIncrement(), "Smartphone", 499.99));
    }

    @GetMapping
    public List<Product> listProducts() {
        return products;
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return products.stream().filter(product -> product.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@RequestBody Product product) {
        Product created = new Product(nextId.getAndIncrement(), product.getName(), product.getPrice());
        products.add(created);
        return created;
    }
}
