package com.example.repository;

import com.example.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Product Repository for Database Operations
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // JpaRepository provides built-in CRUD methods:
    // save(S entity) - Create or Update
    // findById(ID id) - Read by ID
    // findAll() - Read all
    // delete(T entity) - Delete
    // deleteById(ID id) - Delete by ID
}
