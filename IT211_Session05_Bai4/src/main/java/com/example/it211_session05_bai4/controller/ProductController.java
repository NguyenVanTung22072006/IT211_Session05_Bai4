package com.example.it211_session05_bai4.controller;

import com.example.it211_session05_bai4.entity.Product;
import com.example.it211_session05_bai4.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(
            @PathVariable Long id) {
        Product product =
                productService.getProductById(id);
        if (product == null) {
            return ResponseEntity
                    .notFound()
                    .build();
        }
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(
            @Valid @RequestBody Product product) {
        Product savedProduct =
                productService.createProduct(product);
        return ResponseEntity
                .status(201)
                .body(savedProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateFull(
            @PathVariable Long id,
            @Valid @RequestBody Product product) {
        Product updatedProduct =
                productService.updateProduct(id, product);
        if (updatedProduct == null) {
            return ResponseEntity
                    .notFound()
                    .build();
        }
        return ResponseEntity.ok(updatedProduct);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updatePartial(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {
        Product existingProduct =
                productService.getProductById(id);
        if (existingProduct == null) {
            return ResponseEntity
                    .notFound()
                    .build();
        }

        if (updates.containsKey("name")) {
            existingProduct.setName(
                    updates.get("name").toString());
        }

        if (updates.containsKey("price")) {
            existingProduct.setPrice(
                    Double.parseDouble(
                            updates.get("price").toString()
                    ));
        }
        Product updatedProduct =
                productService.createProduct(existingProduct);

        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(
            @PathVariable Long id) {
        boolean deleted =
                productService.deleteProduct(id);
        if (!deleted) {
            return ResponseEntity
                    .notFound()
                    .build();
        }
        return ResponseEntity.ok(
                "Xóa sản phẩm thành công");
    }
}