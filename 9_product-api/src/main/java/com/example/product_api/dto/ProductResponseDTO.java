package com.example.product_api.dto;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Product response information")
public class ProductResponseDTO {

	@Schema(description = "Generated product ID",
			example = "101 .. 102....")
    private Long id;
    private String name;
    private BigDecimal price;
    private Integer stock;
    private String description;

}