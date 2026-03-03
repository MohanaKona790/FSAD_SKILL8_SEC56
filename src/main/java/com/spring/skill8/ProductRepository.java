package com.spring.skill8;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

// ============================================================
// TASK 2: Derived query methods
// TASK 3: JPQL queries using @Query
// ============================================================

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // ============================================================
    // TASK 2a: Derived query - find by category
    // ============================================================
    List<Product> findByCategory(String category);

    // ============================================================
    // TASK 2b: Derived query - find by price between min and max
    // ============================================================
    List<Product> findByPriceBetween(double min, double max);

    // ============================================================
    // TASK 3a: JPQL - Sort all products by price ascending
    // ============================================================
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> findAllSortedByPrice();

    // ============================================================
    // TASK 3b: JPQL - Fetch products above a price value
    // ============================================================
    @Query("SELECT p FROM Product p WHERE p.price > :price ORDER BY p.price ASC")
    List<Product> findExpensiveProducts(@Param("price") double price);

    // ============================================================
    // TASK 3c: JPQL - Fetch products by category
    // ============================================================
    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> findProductsByCategory(@Param("category") String category);
}
