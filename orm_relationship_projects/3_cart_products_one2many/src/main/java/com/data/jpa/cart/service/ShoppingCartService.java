package com.data.jpa.cart.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.jpa.cart.model.CartItem;
import com.data.jpa.cart.model.Product;
import com.data.jpa.cart.model.Cart;
import com.data.jpa.cart.repository.ProductRepository;
import com.data.jpa.cart.repository.CartRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional
public class ShoppingCartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public Cart createCart(String customerName) {
        Cart cart = new Cart();
        cart.setCustomerName(customerName);
        return cartRepository.save(cart);
    }

    public Cart addItem(Long cartId, CartItem item) {
        Cart cart = getCart(cartId);

        Long productId = item.getProduct() != null ? item.getProduct().getId() : null;
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));;

        Optional<CartItem> existingItemOpt = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst();

        if (existingItemOpt.isPresent()) {
            CartItem existingItem = existingItemOpt.get();
            existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
        } else {
            CartItem newItem = new CartItem();
            newItem.setProduct(product);
            newItem.setQuantity(item.getQuantity());
            cart.addItem(newItem);
        }

        product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
        productRepository.save(product);

        return cartRepository.save(cart);
    }

    
    public Cart removeItem(Long cartId, Long itemId) {
        Cart cart = getCart(cartId);

        CartItem toRemove = cart.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("CartItem not found with id: " + itemId));

        Product product = toRemove.getProduct();
        product.setStockQuantity(product.getStockQuantity() + toRemove.getQuantity());
        productRepository.save(product);

        cart.removeItem(toRemove);
//        return cartRepository.save(cart);
        
        return cart;
    }

    @Transactional(readOnly = true)
    public Cart getCart(Long cartId) {
        return cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("ShoppingCart not found with id: " + cartId));
    }

    @Transactional(readOnly = true)
    public List<Cart> getCarts() {
        return cartRepository.findAll();
    }
}
