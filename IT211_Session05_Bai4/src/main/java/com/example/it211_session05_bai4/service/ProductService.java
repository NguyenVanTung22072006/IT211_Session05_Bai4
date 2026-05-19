package com.example.it211_session05_bai4.service;

import com.example.it211_session05_bai4.entity.Product;
import com.example.it211_session05_bai4.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public Product getProductById(Long id) {
        Optional<Product> optionalProduct =
                productRepository.findById(id);
        return optionalProduct.orElse(null);
    }
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
    public Product updateProduct(Long id, Product product) {
        Product existingProduct =
                productRepository.findById(id)
                        .orElse(null);
        if (existingProduct == null) {
            return null;
        }
        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        return productRepository.save(existingProduct);
    }
    public boolean deleteProduct(Long id) {
        Product existingProduct =
                productRepository.findById(id)
                        .orElse(null);
        if (existingProduct == null) {
            return false;
        }
        productRepository.deleteById(id);
        return true;
    }
}