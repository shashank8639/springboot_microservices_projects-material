package java_unit_test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

	private BankAccount account;
	
	@BeforeAll
	static void startTesting(){
		System.out.println("Testing started");
	}
	
	@BeforeEach
	void setUp() {

		account = new BankAccount("Ravi", 10000);
		System.out.println("Bank account created successfully");
	}
	//AAA - Arrange, Act , Assertion
	@Test
	 void testDeposit() {

		account.deposit(5000); //already 10000
		
		assertEquals(15000, account.getBalance());
	}
	
	@Test
	 void testWithDraw() {

		account.withdraw(3000);
		
		assertEquals(7000, account.getBalance());
	}
	
	@Test
	 void testSufficientBalance() {

		assertTrue(account.hasSufficientBalance(5000));
	}
	
	@Test
	 void testInsufficientBalance() {

		assertFalse(account.hasSufficientBalance(20000));
	}
	
	@Test
	 void testAccountHolder() {

		assertNotNull(account.getAccountHolder());
	}
	
	@Test
	 void testInvalidDeposit() {

		assertThrows(IllegalArgumentException.class, ()->{
			account.deposit(-1000);
		});
	}
	
	@Test
	 void testHighAmtWithdrawal() {

		assertThrows(IllegalArgumentException.class, ()->{
			account.withdraw(25000);
		});
	}
	
	@AfterEach
	public void cleanUp() {

		System.out.println("Test Completed");
		System.out.println(account);
		account = null;
	}
	
	@AfterAll
	static void endTesting() {
		System.out.println("All tests completed");
	}
}
