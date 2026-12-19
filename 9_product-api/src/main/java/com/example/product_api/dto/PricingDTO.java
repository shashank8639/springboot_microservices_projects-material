package com.example.product_api.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "ProductV2 pricing response information")
public class PricingDTO {

	private BigDecimal originalPrice;
	private int discountPercentage;
	private BigDecimal discountAmount;
	private BigDecimal finalPrice;
	
	
}
