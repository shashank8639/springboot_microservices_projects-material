package com.example.aopbank.controller;

import com.example.aopbank.dto.TransferRequest;
import com.example.aopbank.dto.TransferReceipt;
import com.example.aopbank.model.Account;
import com.example.aopbank.service.BankService;
import com.example.aopbank.service.OldBankService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.aop.support.AopUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
@Slf4j
public class BankController {

    private final BankService service;
    private final OldBankService oldBankService;

    public BankController(BankService service, OldBankService oldBankService) {
		super();
		this.service = service;
		this.oldBankService = oldBankService;
	}

	@GetMapping("/check-proxy")
    public String checkProxy() {

    	log.info("Class: "+service.getClass().getName());
    	log.info("Is AOP Proxy: "+AopUtils.isAopProxy(service));
    	
    	log.info("Is JDK Proxy: "+AopUtils.isAopProxy(service));
    	
    	log.info("Is CGLIB Proxy: "+AopUtils.isCglibProxy(service));
    	
    	
    	return service.getClass().getName();
	}
    
    @GetMapping("/check-proxy-jdk")
    public String checkJdkProxy() {

    	log.info("Class: "+service.getClass().getName());
    	log.info("Is AOP Proxy: "+AopUtils.isAopProxy(oldBankService));
    	
    	log.info("Is JDK Proxy: "+AopUtils.isAopProxy(oldBankService));
    	
    	log.info("Is CGLIB Proxy: "+AopUtils.isCglibProxy(service));
    	
    	
    	return oldBankService.getClass().getName();
	}
    
    @PostMapping("/deposit")
    public String deposit(@RequestParam double amount) throws InterruptedException {
        return service.deposit(amount);
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam double amount) {
        return service.withdraw(amount);
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam double amount) throws InterruptedException {
        return service.transfer(amount);
    }

    @GetMapping("/accounts")
    public List<Account> accounts() {
        return service.getAccounts();
    }

    @GetMapping("/accounts/{id}")
    public Account account(@PathVariable long id) {
        return service.getAccount(id);
    }

    @GetMapping("/accounts/{id}/balance")
    public BigDecimal balance(@PathVariable long id) {
        return service.checkBalance(id);
    }

    @PostMapping("/transfers")
    public TransferReceipt transfer(@Valid @RequestBody TransferRequest request) {
        return service.transfer(request);
    }
}
