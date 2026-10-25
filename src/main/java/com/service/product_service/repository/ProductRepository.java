package com.service.product_service.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import com.service.product_service.entity.Product;

public interface ProductRepository extends JpaRepository<Product , Long> {
	 Page<Product>findByNameContainingIgnoreCase(String name,Pageable pageable);
	 Page<Product>findByCategoryIgnoreCase(String category , Pageable pageable);
	 Page<Product>findByNameContainingIgnoreCaseAndCategoryIgnoreCase(String name, String category, Pageable pageable);
	 }
