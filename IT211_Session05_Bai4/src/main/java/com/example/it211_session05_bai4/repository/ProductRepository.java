package com.example.it211_session05_bai4.repository;

import com.example.it211_session05_bai4.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {
}