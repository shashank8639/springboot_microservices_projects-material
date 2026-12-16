package com.example.product_api.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.product_api.model.Product;
import com.example.product_api.service.ProductService;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper; 

import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

	// This configuration provides the ObjectMapper bean for the test context
    @TestConfiguration
    static class TestConfig {
        @Bean
        public ObjectMapper objectMapper() {
            // Jackson 3 uses a builder pattern for the immutable ObjectMapper [citation:12]
            return JsonMapper.builder().build();
        }
    }
    
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void givenProductObject_whenCreateProduct_thenReturnSavedProduct() throws Exception {
        Product product = new Product("Smartphone", 800.00);
        Product savedProduct = new Product(1L, "Smartphone", 800.00);

        given(productService.createProduct(any(Product.class))).willReturn(savedProduct);

        mockMvc.perform(post("/api/v1/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(product)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.name", is("Smartphone")))
                .andExpect(jsonPath("$.price", is(800.00)));
    }

    @Test
    void givenListOfProducts_whenGetAllProducts_thenReturnProductsList() throws Exception {
        List<Product> productList = List.of(
                new Product(1L, "Keyboard", 50.00),
                new Product(2L, "Monitor", 200.00)
        );

        given(productService.getAllProducts()).willReturn(productList);

        mockMvc.perform(get("/api/v1/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()", is(2)));
    }

    @Test
    void givenProductId_whenGetProductById_thenReturnProductObject() throws Exception {
        Product product = new Product(1L, "Tablet", 300.00);
        given(productService.getProductById(1L)).willReturn(product);

        mockMvc.perform(get("/api/v1/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Tablet")));
    }

    @Test
    void givenUpdatedProduct_whenUpdateProduct_thenReturnUpdatedObject() throws Exception {
        Product updatedProduct = new Product(1L, "Tablet Ultra", 400.00);
        given(productService.updateProduct(eq(1L), any(Product.class))).willReturn(updatedProduct);

        mockMvc.perform(put("/api/v1/products/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedProduct)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Tablet Ultra")))
                .andExpect(jsonPath("$.price", is(400.00)));
    }

    @Test
    void givenProductId_whenDeleteProduct_thenReturn204() throws Exception {
        willDoNothing().given(productService).deleteProduct(1L);

        mockMvc.perform(delete("/api/v1/products/1"))
                .andExpect(status().isNoContent());
    }
}
