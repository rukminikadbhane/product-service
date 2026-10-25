package com.service.product_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
		@Bean
	public OpenAPI productServiceOpenAPI() {
		return new OpenAPI().info(new Info().title("Product Service API")
				.description("Product catalog CRUD with pagination and search").version("1.0"));
	}

}
