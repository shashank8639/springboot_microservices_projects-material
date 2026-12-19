package com.example.product_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.product_api.model.Product;
import com.example.product_api.service.ProductVersionView;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;

@Tag(name = "Product Management",
description = "API for managing products")
@RestController
@RequestMapping("/api/header/products")
@AllArgsConstructor
public class HeaderProductController {

	private final ProductVersionView view;
	
	@Operation(
    		summary = "Get prudct by ID"
    		)
    @ApiResponses({
    	@ApiResponse(
    			responseCode = "200",
    			description = "Product found successfully"
    			),
    	@ApiResponse(
    			responseCode = "404",
    			description = "Product not found"
    			)
    })
    @GetMapping("/{id}")
    public ResponseEntity<Object> getProductById(
    		@Parameter(description = "Unique ID of the product")
    		@PathVariable Long id,
    		@RequestHeader(value = "X-API-Version", defaultValue = "1")
    		int version) {
        return ResponseEntity.ok(view.select(id, version));
    }
}
