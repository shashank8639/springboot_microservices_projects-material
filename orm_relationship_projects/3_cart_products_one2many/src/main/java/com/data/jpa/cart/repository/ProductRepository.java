package com.data.jpa.cart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.data.jpa.cart.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
