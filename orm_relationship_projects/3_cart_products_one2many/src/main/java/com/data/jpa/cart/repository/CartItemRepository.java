package com.data.jpa.cart.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.data.jpa.cart.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
}
