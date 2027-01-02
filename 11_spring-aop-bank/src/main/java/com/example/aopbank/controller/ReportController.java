package com.example.aopbank.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aopbank.model.Account;
import com.example.aopbank.service.ReportService;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/reports")
@Slf4j
@AllArgsConstructor
public class ReportController {

	private final ReportService service;
	
	@GetMapping("/account")
    public String generateReport() throws InterruptedException {
        return service.generateReport();
    }
}
