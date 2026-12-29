package com.example.aopbank;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class BankApplicationTest {

    @Autowired MockMvc mvc;
    @Autowired JdbcClient db;

    @BeforeEach
    void resetBalances() {
        db.sql("UPDATE accounts SET balance = 10000.00 WHERE id = 1").update();
        db.sql("UPDATE accounts SET balance = 5000.00 WHERE id = 2").update();
    }

    @Test
    void successInvokesAllFourNormalAdvices(CapturedOutput output) throws Exception {
        mvc.perform(get("/api/accounts/1/balance"))
                .andExpect(status().isOk())
                .andExpect(content().string("10000.00"));

        assertThat(output.getAll())
                .contains("[AROUND START] BankService.checkBalance")
                .contains("[BEFORE] BankService.checkBalance")
                .contains("[AFTER RETURNING] BankService.checkBalance")
                .contains("[AFTER] BankService.checkBalance")
                .contains("[AROUND END] BankService.checkBalance")
                .doesNotContain("[AFTER THROWING] BankService.checkBalance");
    }

    @Test
    void baselineAndAopReturnSameData(CapturedOutput output) throws Exception {
        String plain = mvc.perform(get("/api/demo/without-aop/accounts/1"))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        assertThat(output.getAll()).contains("[MANUAL] getAccount started")
                .doesNotContain("[BEFORE] PlainBankService");
        String advised = mvc.perform(get("/api/accounts/1"))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        assertThat(advised).isEqualTo(plain);
    }

    @Test
    void successfulTransferCommits() throws Exception {
        transfer("1000", false, 200);
        assertBalances("9000.00", "6000.00");
    }

    @Test
    void insufficientBalanceRunsThrowingAdvice(CapturedOutput output) throws Exception {
        transfer("20000", false, 409);
        assertBalances("10000.00", "5000.00");
        assertThat(output.getAll())
                .contains("[AFTER THROWING] BankService.transfer")
                .contains("[AFTER] BankService.transfer")
                .contains("[AROUND END] BankService.transfer")
                .doesNotContain("[AFTER RETURNING] BankService.transfer");
    }

    @Test
    void failureAfterDebitRollsBack(CapturedOutput output) throws Exception {
        transfer("1000", true, 500);
        assertBalances("10000.00", "5000.00");
        assertThat(output.getAll()).contains("[AFTER THROWING] BankService.transfer");
    }

    @Test
    void proxyAndSelfInvocation() throws Exception {
        mvc.perform(get("/api/demo/proxy"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.aopProxy").value(true))
                .andExpect(jsonPath("$.classBasedProxy").value(true));
        mvc.perform(get("/api/demo/transaction/external"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.transactionActive").value(true));
        mvc.perform(get("/api/demo/transaction/self-invocation"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.transactionActive").value(false));
    }

    @Test
    void invalidRequestIsRejectedBeforeBusinessMethod(CapturedOutput output) throws Exception {
        transfer("-1", false, 400);
        assertThat(output.getAll()).doesNotContain("[BEFORE] BankService.transfer");
        assertBalances("10000.00", "5000.00");
    }

    private void transfer(String amount, boolean failure, int status) throws Exception {
        mvc.perform(post("/api/transfers")
                        .contentType("application/json")
                        .content("""
                                {"fromAccountId":1,"toAccountId":2,"amount":%s,"simulateFailure":%s}
                                """.formatted(amount, failure)))
                .andExpect(status().is(status));
    }

    private void assertBalances(String first, String second) {
        assertThat(db.sql("SELECT balance FROM accounts WHERE id=1")
                .query(java.math.BigDecimal.class).single()).isEqualByComparingTo(first);
        assertThat(db.sql("SELECT balance FROM accounts WHERE id=2")
                .query(java.math.BigDecimal.class).single()).isEqualByComparingTo(second);
    }
}
