package com.service.product_service.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import java.time.Instant;

public record ProductResponse(
		
		Long id,
		String name,
		String description,
		BigDecimal price,
		int stockQuantity,
		String category,
		Instant createdAt,
		Instant updatedAt) implements Serializable {

}
