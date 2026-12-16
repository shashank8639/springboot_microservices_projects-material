package com.example.product_api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.product_api.dto.ProductRequestDTO;
import com.example.product_api.dto.ProductResponseDTO;
import com.example.product_api.model.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "supplierCost", ignore= true)
	Product toEntity(ProductRequestDTO requestDTO);

	
	ProductResponseDTO toDTO(Product product);

	
}
