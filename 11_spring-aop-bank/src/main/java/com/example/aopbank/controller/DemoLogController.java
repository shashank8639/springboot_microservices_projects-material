package com.example.aopbank.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aopbank.service.DemoLogService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/demo")
@AllArgsConstructor
public class DemoLogController {

	private DemoLogService service;
	
	@GetMapping("/no-aop/withdraw")
	public void withdraw() {

		service.withdraw();
	}
	
	@GetMapping("/no-aop/deposit")
	public void deposit() {

		service.deposit();
	}
}
