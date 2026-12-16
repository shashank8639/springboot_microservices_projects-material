package com.example.product_api.service;

import org.springframework.stereotype.Service;

import com.example.product_api.dto.ProductRequestDTO;
import com.example.product_api.dto.ProductResponseDTO;
import com.example.product_api.exception.ResourceNotFoundException;
import com.example.product_api.mapper.ProductMapper;
import com.example.product_api.model.Product;
import com.example.product_api.repository.ProductRepository;

import lombok.AllArgsConstructor;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product with id: " + id+" is not found"));
    }

    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {
    	
    	Product product = productMapper.toEntity(requestDTO);
    			
    	productRepository.save(product);
    	
    	ProductResponseDTO response = productMapper.toDTO(product);
        return response;
    }

//    public Product updateProduct(Long id, Product productDetails) {
//        Product product = getProductById(id);
//        product.setName(productDetails.getName());
//        product.setPrice(productDetails.getPrice());
//        return productRepository.save(product);
//    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }
}