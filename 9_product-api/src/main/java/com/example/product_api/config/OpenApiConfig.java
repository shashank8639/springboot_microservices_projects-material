package com.example.product_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI productOpenAPI() {

		return new OpenAPI()
				.info(new Info()
						.title("Product Management API")
						.description("REST API for managing products")
						.version("1.0.0"));
						
	}
}

