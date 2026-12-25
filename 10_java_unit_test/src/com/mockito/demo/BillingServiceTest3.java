package com.mockito.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class BillingServiceTest3 {

	@Mock //Fake object
	private ProductRepository repository;
	
	@InjectMocks
	private BillingService service;
	
	private int productId;
	private int quantity;
	
	@BeforeAll
	static void startTesting() {

		System.out.println("Testing started");
	}
	
	@BeforeEach
	void setUp() {
		productId = 101;
		quantity = 3;
		
		System.out.println("Test data initialized");
	}
	
	
	@Test
	void testBill() {
		
		//test on mock  stubbing (predicting a value should be returned)
		when(repository.getPrice(101))
		.thenReturn(1000.0);
		
		double bill = service.calculateBill(101, 2);
		// expecting the value by comparision
		assertEquals(2000.0, bill);
	}
	
	@Test
	 void testRepoMethodInvocation() {

		//stubbing
		when(repository.getPrice(productId))
		.thenReturn(1000.0);
		
		service.calculateBill(productId, quantity);

		verify(repository, times(1)).getPrice(productId);
	}
	
	@Test
	 void testRepoNegativeInvocation() {

		//stubbing
		when(repository.getPrice(productId))
		.thenReturn(1000.0);
		
		service.calculateBill(productId, -3);

		verify(repository, never()).getPrice(productId);
	}
	
	@AfterEach
	 void cleanUpResource() {

		productId = 0;
		quantity = 0;
		System.out.println("Resource is init to 0");
	}
	
	@AfterAll
	static void cleanCompleted() {
		System.out.println("All tests are done");
	}
}
