package com.assignment.assignment.service;

import com.assignment.assignment.model.Product;
import com.assignment.assignment.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Override
    public Product getProductById(Integer id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("product not found"));
    }

    @Override
    public Product addProduct(Product product) {
        return repo.save(product);
    }

    @Override
    public Product updateProduct(Integer id) {
        return null;
    }

    @Override
    public void deleteProduct(Integer id) {
        repo.deleteById(id);
    }
}
