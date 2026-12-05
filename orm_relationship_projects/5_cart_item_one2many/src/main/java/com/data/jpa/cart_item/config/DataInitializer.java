package com.data.jpa.cart_item.config;

import com.data.jpa.cart_item.model.CartItem;
import com.data.jpa.cart_item.model.ShoppingCart;
import com.data.jpa.cart_item.repository.ShoppingCartRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ShoppingCartRepository cartRepository;

    @Override
    public void run(String... args) {

        // Prevent duplicate data on application restart
        if (cartRepository.count() > 0) {
            return;
        }

        ShoppingCart cart = new ShoppingCart();
        cart.setCustomerName("Rahul");

        CartItem item1 = new CartItem();
        item1.setProductName("Rice");
        item1.setPrice(1200);

        CartItem item2 = new CartItem();
        item2.setProductName("Milk");
        item2.setPrice(60);

        CartItem item3 = new CartItem();
        item3.setProductName("Bread");
        item3.setPrice(45);

        cart.addItem(item1);
        cart.addItem(item2);
        cart.addItem(item3);

        cartRepository.save(cart);

        System.out.println("Sample shopping cart created successfully");
    }
}
