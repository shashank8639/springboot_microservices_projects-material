package com.data.jpa.cart.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.data.jpa.cart.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {
}
