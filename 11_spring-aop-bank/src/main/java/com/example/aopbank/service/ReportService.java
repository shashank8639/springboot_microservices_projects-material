package com.example.aopbank.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ReportService {

	record AccountProfile(
			String name,
			String address,
			String accountType) {
		}

	public String generateReport() throws InterruptedException {

		String name= fetchAccount().name();
		String address = fetchAccount().address();
		
		String type = fetchAccount().address();
		
		return name+" - "+address+" - "+type;
	}
	
	private AccountProfile fetchAccount() throws InterruptedException {

		log.debug("Calling external account profile API while generating reports");

		//Simulating External API call
		Thread.sleep(800);
		
		return new AccountProfile("Ravi", "Hyderabad", "Savings");
	}
	
	
}
