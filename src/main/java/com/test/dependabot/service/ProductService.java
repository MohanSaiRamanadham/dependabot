package com.test.dependabot.service;



import com.test.dependabot.entity.NotFoundException;
import com.test.dependabot.entity.Product;
import com.test.dependabot.entity.ProductDto;
import com.test.dependabot.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> list() {
        return repo.findAll();
    }

    public Product get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Product not found: " + id));
    }

    public List<Product> searchByName(String q) {
        if (q == null || q.isBlank()) return list();
        return repo.findByNameContainingIgnoreCase(q.trim());
    }

    @Transactional
    public Product create(ProductDto dto) {
        Product p = new Product();
        p.setName(dto.name());
        p.setPrice(dto.price());
        return repo.save(p);
    }

    @Transactional
    public Product update(Long id, ProductDto dto) {
        Product p = get(id);
        p.setName(dto.name());
        p.setPrice(dto.price());
        return p;
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Product not found: " + id);
        repo.deleteById(id);
    }
}
