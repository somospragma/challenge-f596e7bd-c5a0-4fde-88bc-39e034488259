package com.pragma.products;

import com.pragma.products.model.Product;
import com.pragma.products.service.ProductService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {
    @Test
    public void testAddProduct() {
        ProductService productService = new ProductService();
        Product product = new Product("Test Product", 10.0, 100, "Test Category");
        productService.addProduct(product);
        assertEquals(1, productService.getProducts().size());
    }

    @Test
    public void testGetProductsByCategory() {
        ProductService productService = new ProductService();
        Product product1 = new Product("Test Product 1", 10.0, 100, "Test Category");
        Product product2 = new Product("Test Product 2", 20.0, 200, "Another Category");
        productService.addProduct(product1);
        productService.addProduct(product2);
        List<Product> products = productService.getProductsByCategory("Test Category");
        assertEquals(1, products.size());
    }
}