package com.mockito.demo;

import static org.mockito.Mockito.when;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class BillServiceTest2 {

	@Mock //Fake object
	private ProductRepository repository;
	
	@InjectMocks
	private BillingService service;
	
	
	void testBill() {
		
		//test on mock  stubbing (predicting a value should be returned)
		when(repository.getPrice(101))
		.thenReturn(1000.0);
		
		// expecting the value by comparision
		assertEquals(2000.0, service.calculateBill(101, 2));
	}
}
