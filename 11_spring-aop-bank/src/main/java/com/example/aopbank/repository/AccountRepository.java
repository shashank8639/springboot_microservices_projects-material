package com.example.aopbank.repository;

import com.example.aopbank.exception.BankException;
import com.example.aopbank.model.Account;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public class AccountRepository {

    private final JdbcClient jdbcClient;

    private final RowMapper<Account> accountMapper = (rs, rowNum) ->
            new Account(rs.getLong("id"), rs.getString("holder_name"),
                    rs.getBigDecimal("balance"));

    public AccountRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<Account> findAll() {
        return jdbcClient.sql("SELECT * FROM accounts ORDER BY id")
                .query(accountMapper).list();
    }

    public Account findById(long id) {
        return jdbcClient.sql("SELECT * FROM accounts WHERE id = :id")
                .param("id", id)
                .query(accountMapper).optional()
                .orElseThrow(() -> new BankException(HttpStatus.NOT_FOUND, "Account not found"));
    }

    // Acquire row locks in a consistent order inside a transaction.
    public Account findByIdForUpdate(long id) {
        return jdbcClient.sql("SELECT * FROM accounts WHERE id = :id FOR UPDATE")
                .param("id", id)
                .query(accountMapper).optional()
                .orElseThrow(() -> new BankException(HttpStatus.NOT_FOUND, "Account not found"));
    }

    public void changeBalance(long id, BigDecimal delta) {
        jdbcClient.sql("UPDATE accounts SET balance = balance + :delta WHERE id = :id")
                .param("delta", delta)
                .param("id", id)
                .update();
    }
}
