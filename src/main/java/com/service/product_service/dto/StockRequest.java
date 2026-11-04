package com.service.product_service.dto;

import jakarta.validation.constraints.Min;

public record StockRequest(@Min(1) int quantity) {

}
