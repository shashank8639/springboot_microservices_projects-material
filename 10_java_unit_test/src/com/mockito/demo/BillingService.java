package com.mockito.demo;

public class BillingService {

	private ProductRepository repository;

	public BillingService(ProductRepository repository) {
		super();
		this.repository = repository;
	}
	
	public double calculateBill(int productId, int quantity) {

		double price = repository.getPrice(productId);
		
		return price * quantity;
	}
}
