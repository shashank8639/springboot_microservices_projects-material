package com.data.jpa.cart_item.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cart_item")
@Getter
@Setter
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    private double price;
    
    @ManyToOne(fetch= FetchType.LAZY)
    @JsonBackReference
    private ShoppingCart cart;
    
}