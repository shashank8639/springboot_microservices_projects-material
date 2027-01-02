package com.example.aopbank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.aopbank.model.Account;
import com.example.aopbank.service.ReportService;
import com.example.aopbank.service.StatementService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/statements")
@Slf4j
@AllArgsConstructor
public class StatementController {

	private final StatementService service;
	
	@PostMapping("/generate")
    public String generate() throws InterruptedException {
        return service.generateStatement();
    }

    @GetMapping("/clear")
    public String accounts() {
        return service.clearStatement();
    }
}
