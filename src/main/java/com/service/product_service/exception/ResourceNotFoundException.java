package com.service.product_service.exception;

import org.jspecify.annotations.Nullable;

public class ResourceNotFoundException  extends RuntimeException{
	public ResourceNotFoundException(String message) {
		super(message);
	}


}
