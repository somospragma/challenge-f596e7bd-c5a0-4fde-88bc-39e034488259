package com.pragma.products.controller;

import com.pragma.products.model.Product;
import com.pragma.products.service.ProductService;

public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    public void createProduct(Product product) {
        productService.addProduct(product);
    }

    public List<Product> getProductsByCategory(String category) {
        return productService.getProductsByCategory(category);
    }
}