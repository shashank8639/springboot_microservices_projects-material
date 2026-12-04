package com.data.jpa.cart.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.jpa.cart.model.CartItem;
import com.data.jpa.cart.model.Cart;
import com.data.jpa.cart.service.ShoppingCartService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("api/shopping")
@AllArgsConstructor
public class ShoppingController {

    private final ShoppingCartService cartService;

    @PostMapping
    public Cart createCart(@RequestBody String customerName) {
        return cartService.createCart(customerName);
    }

    @PostMapping("/{cartId}/items")
    public Cart addItem(
            @PathVariable Long cartId,
            @RequestBody CartItem item) {
        return cartService.addItem(cartId, item);
    }

    @DeleteMapping("/{cartId}/items/{itemId}")
    public Cart removeItem(
            @PathVariable Long cartId,
            @PathVariable Long itemId) {
        return cartService.removeItem(cartId, itemId);
    }

    @GetMapping("/{cartId}")
    public Cart getCart(@PathVariable Long cartId) {
        return cartService.getCart(cartId);
    }

    @GetMapping("/carts")
    public List<Cart> getCarts() {
        return cartService.getCarts();
    }
}
