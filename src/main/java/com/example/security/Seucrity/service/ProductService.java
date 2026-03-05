package com.example.security.Seucrity.service;

import com.example.security.Seucrity.entity.Product;
import com.example.security.Seucrity.repository.Productrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private Productrepository productrepository;

    public List<Product> getAllProducts(){
        return productrepository.findAll();
    }
    public Product saveProduct(Product product){
        return productrepository.save(product);
    }
}
