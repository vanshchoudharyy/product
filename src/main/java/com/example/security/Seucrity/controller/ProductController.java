package com.example.security.Seucrity.controller;

import com.example.security.Seucrity.entity.Product;
import com.example.security.Seucrity.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService service;

    @GetMapping
    public List<Product> getProducts(){
        return service.getAllProducts();
    }
    @GetMapping
    public Product addProduct(@RequestBody Product product){
        return service.saveProduct(product);
    }
}
