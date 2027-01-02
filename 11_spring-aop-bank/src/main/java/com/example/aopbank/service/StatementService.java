package com.example.aopbank.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class StatementService {
	
	//Most dangerous statement creates memoryleak
	private final List<byte[]> generatedReports
	         = new ArrayList<>();
	
	public String generateStatement() {

		
		//Simulating 10MiB report
		byte[] report = new byte[10*1024*1024];
		
		generatedReports.add(report);
		
		log.info("Reports retained: {}",
				generatedReports.size());
		
		return "Statement generated successfully";
	}

	public String clearStatement() {

		generatedReports.clear();
		
		return "All retained reports";
	}

}
