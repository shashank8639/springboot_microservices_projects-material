package com.data.jpa.cart_item.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.data.jpa.cart_item.model.CartItem;
import com.data.jpa.cart_item.model.ShoppingCart;
import com.data.jpa.cart_item.service.ShoppingCartService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("api/shopping")
@AllArgsConstructor
public class ShoppingController {

	private ShoppingCartService cartService;
	
	@PostMapping
	public ShoppingCart createCart(@RequestBody
			String cart) {

		return cartService.createCart(cart);
	}
	
	@PostMapping("/{cartId}/items") 
	public ShoppingCart addItem(
			@PathVariable Long cartId,
			@RequestBody CartItem item
			) {

		return cartService.addItem(cartId, item);
	}
	
	@GetMapping("/display")
	public String displayCarts() {
		
		cartService.displayAllCarts();
		return "Check the console screen";
	}
	
	
	@GetMapping("/{cartId}")
	public ShoppingCart getCart(@PathVariable Long cartId) {

		return cartService.getCart(cartId);
	}
	
	@GetMapping("/carts")
	public List<ShoppingCart> getCarts() {

		return cartService.getCarts();
	}
}
