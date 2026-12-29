package com.example.aopbank.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DemoLogService {

	public void withdraw() {
		log.info("withdraw method started");
		
		
		//simulating withdraw operation
		System.out.println("money is withdrawn");
		
		
		log.info("withdraw method is completed");
	}

	public void deposit() {

		log.info("deposit method started");
		
		//simulating withdraw operation
		System.out.println("money is withdrawn");
		
		log.info("deposit method is completed");
	}

	
}
