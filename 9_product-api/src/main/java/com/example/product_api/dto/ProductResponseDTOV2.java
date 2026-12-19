package com.example.product_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Product V2 response information")
public class ProductResponseDTOV2 {

	@Schema(description = "Generated product ID",
			example = "101 .. 102....")
	private Long id;
	private String name;
	private Integer stock;
	private PricingDTO pricing;
}
