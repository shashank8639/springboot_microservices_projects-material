package com.data.jpa.cart_item.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.data.jpa.cart_item.model.ShoppingCart;


public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, Long> {


	@Query("""
			select c
			
			from ShoppingCart c
			LEFT JOIN FETCH c.items
			""")
	List<ShoppingCart> findAllWithItems();

}
