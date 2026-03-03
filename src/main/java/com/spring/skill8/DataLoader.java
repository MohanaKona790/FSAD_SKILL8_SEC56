package com.spring.skill8;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// ============================================================
// TASK 5: Insert sample product records on startup
// ============================================================

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only insert if table is empty
        if (productRepository.count() == 0) {
            productRepository.save(new Product("Apple iPhone 15",   "Electronics", 79999.00));
            productRepository.save(new Product("Samsung Galaxy S23","Electronics", 69999.00));
            productRepository.save(new Product("Sony Headphones",   "Electronics", 12999.00));
            productRepository.save(new Product("Nike Running Shoes","Footwear",     8999.00));
            productRepository.save(new Product("Adidas Sneakers",   "Footwear",     6999.00));
            productRepository.save(new Product("Cotton T-Shirt",    "Clothing",     1299.00));
            productRepository.save(new Product("Denim Jeans",       "Clothing",     2499.00));
            productRepository.save(new Product("Laptop Dell XPS",   "Electronics", 95000.00));
            productRepository.save(new Product("Yoga Mat",          "Sports",       1999.00));
            productRepository.save(new Product("Cricket Bat",       "Sports",       3499.00));
            System.out.println("✅ Sample products inserted successfully!");
        }
    }
}
