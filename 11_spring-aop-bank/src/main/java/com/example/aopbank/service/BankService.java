package com.example.aopbank.service;

import com.example.aopbank.dto.TransferReceipt;
import com.example.aopbank.dto.TransferRequest;
import com.example.aopbank.exception.BankException;
import com.example.aopbank.exception.SimulatedTransferException;
import com.example.aopbank.model.Account;
import com.example.aopbank.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BankService {

    private final AccountRepository repository;

    public BankService(AccountRepository repository) {
        this.repository = repository;
    }

    public String deposit(double amount) throws InterruptedException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount deposit should be positive");
        }

        
        return "Deposited: " + amount;
    }

    public String withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Insufficient Funds");
        }

        return "Withdrawn: " + amount;
    }

    public String transfer(double amount) throws InterruptedException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        Thread.sleep(3000);
        
        return "Transferred: " + amount;
    }
    
    // Business logic only. There are no manual calls to the aspect.
    public List<Account> getAccounts() {
        return repository.findAll();
    }

    public Account getAccount(long id) {
        return repository.findById(id);
    }

    public BigDecimal checkBalance(long id) {
        return repository.findById(id).balance();
    }

    @Transactional
    public TransferReceipt transfer(TransferRequest request) {
        long from = request.fromAccountId();
        long to = request.toAccountId();
        BigDecimal amount = request.amount();

        if (from == to) {
            throw new BankException(HttpStatus.BAD_REQUEST, "Choose different accounts");
        }
        if (amount == null || amount.signum() <= 0 || amount.scale() > 2) {
            throw new BankException(HttpStatus.BAD_REQUEST, "Invalid amount");
        }

        // Lock both accounts, smallest ID first, to avoid conflicting transfers.
        Account first = repository.findByIdForUpdate(Math.min(from, to));
        Account second = repository.findByIdForUpdate(Math.max(from, to));
        Account sender = first.id() == from ? first : second;

        if (sender.balance().compareTo(amount) < 0) {
            throw new BankException(HttpStatus.CONFLICT, "Insufficient balance");
        }

        repository.changeBalance(from, amount.negate());

        // Classroom experiment: what happens if failure occurs after debit?
        if (request.simulateFailure()) {
            throw new SimulatedTransferException();
        }

        repository.changeBalance(to, amount);

        return new TransferReceipt(from, to, amount, "SUCCESS");
    }
}
