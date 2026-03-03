package com.spring.skill8;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Get all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Add product
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Derived: Find by category
    public List<Product> getByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    // Derived: Find by price range
    public List<Product> getByPriceRange(double min, double max) {
        return productRepository.findByPriceBetween(min, max);
    }

    // JPQL: All products sorted by price
    public List<Product> getSortedByPrice() {
        return productRepository.findAllSortedByPrice();
    }

    // JPQL: Products above a price
    public List<Product> getExpensiveProducts(double price) {
        return productRepository.findExpensiveProducts(price);
    }

    // JPQL: Products by category
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findProductsByCategory(category);
    }
}
