package com.example.aopbank.service.impl;

import org.springframework.stereotype.Service;

import com.example.aopbank.service.OldBankService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OldBankServiceImpl implements OldBankService {

	@Override
	public void withdraw() {

		log.info("JDK Proxy service class");
		
	}

	
}
