package com.spring.skill8;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// ============================================================
// TASK 4: REST controller endpoints
// ============================================================

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // GET all products
    // URL: GET http://localhost:8080/products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    // ADD product
    // URL: POST http://localhost:8080/products
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        return new ResponseEntity<>(productService.addProduct(product), HttpStatus.CREATED);
    }

    // ============================================================
    // TASK 4a: /products/category/{category}
    // URL: GET http://localhost:8080/products/category/Electronics
    // ============================================================
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        List<Product> products = productService.getByCategory(category);
        if (products.isEmpty()) {
            return new ResponseEntity<>("No products found in category: " + category, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    // ============================================================
    // TASK 4b: /products/filter?min=&max=
    // URL: GET http://localhost:8080/products/filter?min=100&max=500
    // ============================================================
    @GetMapping("/filter")
    public ResponseEntity<?> getByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {
        List<Product> products = productService.getByPriceRange(min, max);
        if (products.isEmpty()) {
            return new ResponseEntity<>("No products found in price range: " + min + " - " + max, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    // ============================================================
    // TASK 4c: /products/sorted
    // URL: GET http://localhost:8080/products/sorted
    // ============================================================
    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> getSortedByPrice() {
        return new ResponseEntity<>(productService.getSortedByPrice(), HttpStatus.OK);
    }

    // ============================================================
    // TASK 4d: /products/expensive/{price}
    // URL: GET http://localhost:8080/products/expensive/500
    // ============================================================
    @GetMapping("/expensive/{price}")
    public ResponseEntity<?> getExpensiveProducts(@PathVariable double price) {
        List<Product> products = productService.getExpensiveProducts(price);
        if (products.isEmpty()) {
            return new ResponseEntity<>("No products found above price: " + price, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}
