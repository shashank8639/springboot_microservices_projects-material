package com.mockito.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

public class BillingServiceTest {

	@Test
	public void testCalculateBill() {

		//Mock object is given {it doesn't create real obj so no DB calls}
		ProductRepository repository = mock(ProductRepository.class);
		
		//Actual object 
		BillingService service = new BillingService(repository);
		
		//Stubbing - predicting a given value
		when(repository.getPrice(1)).thenReturn(1000.0);
		
		//Execute actual service method
		double bill = service.calculateBill(1, 3);
		
		//verify using junit
		assertEquals(3000.0, bill);
	}
	
	@Test
	void testRepositoryFailure() {
		
		//Mock object is given {it doesn't create real obj so no DB calls}
		ProductRepository repository = mock(ProductRepository.class);
		
		//Test mock object
		when(repository.getPrice(1))
		.thenThrow(new RuntimeException("Database unavailable"));
		
		BillingService service = new BillingService(repository);
		
		
		//assert the value {verifying when}
		assertThrows(RuntimeException.class, 
				() -> service.calculateBill(1, 3));
		
		
	}
}
