package com.service.product_service.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductRequest(
		
		@NotBlank(message="name is required")
		@Size(max=150)
		String name,
		
		@Size(max=1000)
		String description,
		
		@NotNull(message="price is required")
		@DecimalMin(value="0.01", message="price must be greater than 0")
		BigDecimal price,
		
		@Min(value=0, message="stock cannot be negative")
		int stockQuantity,
		
		@NotBlank(message="category is required")
		@Size(max=100)
		String category
		
		
		
		) {

}
