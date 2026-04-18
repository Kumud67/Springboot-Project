package com.example.service;

import com.example.model.Product;
import com.example.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Product Service - Business Logic Layer
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    /**
     * Create a new product
     */
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    /**
     * Get all products
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Get product by ID
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    /**
     * Update an existing product
     */
    public Optional<Product> updateProduct(Long id, Product productDetails) {
        Optional<Product> product = productRepository.findById(id);
        if (product.isPresent()) {
            Product prod = product.get();
            if (productDetails.getName() != null) {
                prod.setName(productDetails.getName());
            }
            if (productDetails.getDescription() != null) {
                prod.setDescription(productDetails.getDescription());
            }
            if (productDetails.getPrice() != null) {
                prod.setPrice(productDetails.getPrice());
            }
            if (productDetails.getQuantity() != null) {
                prod.setQuantity(productDetails.getQuantity());
            }
            return Optional.of(productRepository.save(prod));
        }
        return Optional.empty();
    }

    /**
     * Delete a product
     */
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
