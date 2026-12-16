package com.example.product_api.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.product_api.exception.ResourceNotFoundException;
import com.example.product_api.model.Product;
import com.example.product_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product(1L, "Laptop", 1200.00);
    }

    @Test
    void givenProductObject_whenSaveProduct_thenReturnProductObject() {
        given(productRepository.save(product)).willReturn(product);

        Product savedProduct = productService.createProduct(product);

        assertThat(savedProduct).isNotNull();
        assertThat(savedProduct.getId()).isEqualTo(1L);
    }

    @Test
    void givenProductsList_whenGetAllProducts_thenReturnProductsList() {
        Product product2 = new Product(2L, "Mouse", 25.00);
        given(productRepository.findAll()).willReturn(List.of(product, product2));

        List<Product> productList = productService.getAllProducts();

        assertThat(productList).hasSize(2);
    }

    @Test
    void givenProductId_whenGetProductById_thenReturnProductObject() {
        given(productRepository.findById(1L)).willReturn(Optional.of(product));

        Product foundProduct = productService.getProductById(1L);

        assertThat(foundProduct).isNotNull();
        assertThat(foundProduct.getName()).isEqualTo("Laptop");
    }

    @Test
    void givenInvalidProductId_whenGetProductById_thenThrowException() {
        given(productRepository.findById(99L)).willReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> productService.getProductById(99L));
    }

    @Test
    void givenProductObject_whenUpdateProduct_thenReturnUpdatedProduct() {
        given(productRepository.findById(1L)).willReturn(Optional.of(product));
        given(productRepository.save(any(Product.class))).willReturn(product);

        Product updatedInfo = new Product("Laptop Pro", 1500.00);
        Product updatedProduct = productService.updateProduct(1L, updatedInfo);

        assertThat(updatedProduct.getName()).isEqualTo("Laptop Pro");
        assertThat(updatedProduct.getPrice()).isEqualTo(1500.00);
    }

    @Test
    void givenProductId_whenDeleteProduct_thenNothing() {
        given(productRepository.findById(1L)).willReturn(Optional.of(product));
        willDoNothing().given(productRepository).delete(product);

        productService.deleteProduct(1L);

        verify(productRepository, times(1)).delete(product);
    }
}
