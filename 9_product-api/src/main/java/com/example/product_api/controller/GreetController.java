package com.example.product_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class GreetController {

	@GetMapping("/welcome")
	public String greet() {
		return "<h1> Hello Everyone, Welcome to ASHOKIT";
	}
}
