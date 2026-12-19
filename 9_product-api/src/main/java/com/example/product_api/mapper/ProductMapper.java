package com.example.product_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.product_api.dto.PricingDTO;
import com.example.product_api.dto.ProductRequestDTO;
import com.example.product_api.dto.ProductResponseDTO;
import com.example.product_api.dto.ProductResponseDTOV2;
import com.example.product_api.model.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "supplierCost", ignore= true)
	Product toEntity(ProductRequestDTO requestDTO);

	
	ProductResponseDTO toDTO(Product product);

	@Mapping(source = "product.id", target = "id")
	@Mapping(source = "product.name", target = "name")
	@Mapping(source = "product.stock", target = "stock")
	@Mapping(source = "pricing", target = "pricing")
	ProductResponseDTOV2 toResponseV2(ProductResponseDTO product, PricingDTO pricing);
}
