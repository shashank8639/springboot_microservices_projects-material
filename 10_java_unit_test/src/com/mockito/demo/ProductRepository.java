package com.mockito.demo;

public class ProductRepository {

	public double getPrice(int productId) {

		System.out.println("Product repository method executed");
		
		return 500;
	}

}
