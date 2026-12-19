package com.example.product_api.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

import com.example.product_api.dto.PricingDTO;
import com.example.product_api.dto.ProductResponseDTO;
import com.example.product_api.dto.ProductResponseDTOV2;
import com.example.product_api.mapper.ProductMapper;
import com.example.product_api.model.Product;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductVersionView {

	private final ProductService productService;
	private final ProductMapper productMapper;
	
	public Object select(long id, int version) {
		
		Product product = productService.getProductById(id);
		
		ProductResponseDTO response1 = productMapper.toDTO(product);
		
		if(version == 1) {
			return response1;
		}
		
		//set original price, set discount%, set discountAmt,set finalPrice
		BigDecimal original = product.getPrice();
		BigDecimal discountAmt = original.multiply(new BigDecimal("0.20"))
				          .setScale(2, RoundingMode.HALF_UP);
		
		PricingDTO priceDTO = new PricingDTO();
		
		priceDTO.setOriginalPrice(original);
		priceDTO.setDiscountPercentage(20);
		priceDTO.setDiscountAmount(discountAmt);
		priceDTO.setFinalPrice(original.subtract(discountAmt));
		
		ProductResponseDTOV2 response2 = productMapper.toResponseV2(response1, priceDTO);
		
		return response2;
		
	}
}
