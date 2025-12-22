package com.test.dependabot.repository;


import com.test.dependabot.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Safe search example (prevents SQL injection patterns by not building SQL strings manually)
    List<Product> findByNameContainingIgnoreCase(String namePart);
}