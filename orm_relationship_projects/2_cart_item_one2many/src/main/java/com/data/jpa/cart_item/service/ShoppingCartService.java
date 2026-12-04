package com.data.jpa.cart_item.service;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.data.jpa.cart_item.model.CartItem;
import com.data.jpa.cart_item.model.ShoppingCart;
import com.data.jpa.cart_item.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService {

    private final ShoppingCartRepository cartRepository;
    private final EntityManager entityManager;

    public ShoppingCartService(ShoppingCartRepository cartRepository,
                               EntityManager entityManager) {
        this.cartRepository = cartRepository;
        this.entityManager = entityManager;
    }

    // ---------- CREATE ----------

    @Transactional
    public ShoppingCart createCart(String customerName) {
        ShoppingCart cart = new ShoppingCart();
        cart.setCustomerName(customerName);
        return cartRepository.save(cart);
    }

    @Transactional
    public ShoppingCart addItem(Long cartId, CartItem item) {
        ShoppingCart cart = cartRepository.findById(cartId).orElseThrow();
        
        cart.addItem(item);                  // helper keeps both sides in sync
        return cartRepository.save(cart);
    }
    
    public ShoppingCart getCart(Long cartId) {

        ShoppingCart cart = cartRepository.findById(cartId).orElseThrow();

        return cart;
	}
    
    public List<ShoppingCart> getCarts() {


        return cartRepository.findAll();
	}

    // ---------- READ ----------

    @Transactional(readOnly = true)
    public List<CartItem> getItems(Long cartId) {
        return cartRepository.findById(cartId).orElseThrow().getItems();
    }

    // ---------- THE DEMO METHOD (orphanRemoval) ----------

    @Transactional
    public void removeItem(Long cartId, Long itemId) {

        ShoppingCart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new IllegalArgumentException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        // This single call triggers the orphan DELETE.
        cart.removeItem(item);

        // Force the flush so the SQL appears immediately in the log.
        entityManager.flush();
    }

    // ---------- For the test: count raw rows ----------

    @Transactional(readOnly = true)
    public long countAllItems() {
        return entityManager
                .createQuery("select count(i) from CartItem i", Long.class)
                .getSingleResult();
    }
}