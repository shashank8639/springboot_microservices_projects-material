package com.data.jpa.cart_item.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.data.jpa.cart_item.model.CartItem;

public interface CartItemRepository
        extends JpaRepository<CartItem, Long> {

}