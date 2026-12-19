package com.example.product_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="Greet management",
		description="API for greeting customers")
@RestController
@RequestMapping("/api")
public class GreetController {

	@Operation(summary = "Greet Services",
			description="A greet to all customers")
	@GetMapping("/welcome")
	public String greet() {
		return "<h1> Hello Everyone, Welcome to ASHOKIT";
	}
}

// @Tag -Controller @Operation on methods
// response according to Status code
// - ApiResponse (single use)
// - To store multiple case  - ApiResponses { }