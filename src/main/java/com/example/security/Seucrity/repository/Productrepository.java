package com.example.security.Seucrity.repository;

import com.example.security.Seucrity.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Productrepository extends JpaRepository<Product,String> {
}
