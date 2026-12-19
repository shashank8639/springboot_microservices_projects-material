package com.example.product_api.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "All fields are required to create a Product")
public class ProductRequestDTO {

	@Schema(
			description = "Name of the product",
			example = "Notebook or electronic product names"
			)
	
	@NotBlank(message=" Product  name is required")
	private String name;
	
	@Schema(
			description = "Selling price of product",
			example = "80.00"
			)
	
	@NotNull(message = "Price is required")
	@Positive(message = "Price must be greater than zero")
	private BigDecimal price;
	
	
	
	@NotNull(message = "Stock is required")
	@Min(value = 0, message="Stock cannot be negative")
	@Max(value= 10000, message="Maximum stock is 10000")
	private Integer stock;
	
	@Size(max=200, message="Description cannot exceed 200 characters")
	private String description;
}
