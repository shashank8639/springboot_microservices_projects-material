package com.example.aopbank.service;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class BankTransactionService {

	private final JdbcClient jdbcClient;
	
	@Autowired
	@Lazy //spring managed bean + TransactionInterceptor
	private BankTransactionService self;

    public void processTransfer(int senderId,
                                int receiverId,
                                BigDecimal amount) {

        // Step 1: Validate request
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException(
                "Invalid transfer amount");
        }

        // Step 2: External API verification
        verifyCustomer(senderId);

        // Step 3: Perform database operations
        self.transferMoney(senderId, receiverId, amount);
//        this.transferMoney(senderId, receiverId, amount);
    }

    private void verifyCustomer(int senderId) {

        // Simulating a third-party verification API
        log.info("Customer verification successful");
    }

    @Transactional
    public void transferMoney(int senderId,
                              int receiverId,
                              BigDecimal amount) {

        log.info("Transaction Active: {}",
            TransactionSynchronizationManager
                .isActualTransactionActive());

        // Debit sender
        int debited = jdbcClient.sql("""
            UPDATE demo_accounts
            SET balance = balance - :amount
            WHERE id = :id AND balance >= :amount
            """)
            .param("amount", amount)
            .param("id", senderId)
            .update();

        if (debited == 0) {
            throw new RuntimeException(
                "Invalid account or insufficient balance");
        }

        log.info("Sender debited successfully");

        // Credit receiver
        int credited = jdbcClient.sql("""
            UPDATE demo_accounts
            SET balance = balance + :amount
            WHERE id = :id
            """)
            .param("amount", amount)
            .param("id", receiverId)
            .update();

        if (credited == 0) {
            throw new RuntimeException(
                "Receiver account not found");
        }

        log.info("Receiver credited successfully");
    }

}
