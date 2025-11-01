package com.assignment.assignment.service;


import com.assignment.assignment.model.Product;

import java.util.List;

public interface ProductService {
    public List<Product> getAllProducts();
    public Product getProductById(Integer id);
    public Product addProduct(Product product);

    public Product updateProduct(Integer id);

    public void deleteProduct(Integer id);
}
