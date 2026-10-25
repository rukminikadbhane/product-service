package com.service.product_service.entity;

import java.math.BigDecimal;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name="products")
public class Product {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false,length=150)
private String name;
	
	@Column(length=1000)
	private String description;
	
	@Column(nullable=false, precision=10, scale=2)
	private BigDecimal price;
	
	@Column(name="stock_quantity", nullable=false)
	private int stockQuantity;
	
	@Column(nullable=false, length=100)
	private String category;
	
	@Column(name="created_at", nullable=false)
	private Instant createdAt;
	
	@Column(name="updated_at", nullable=false)
	private Instant updatedAt;
	
	@PrePersist
	void onCreate() {
     Instant now=Instant.now();
		this.createdAt=now;
		this.updatedAt=now;
	}
	@PreUpdate
	void onUpdate() {
		this.updatedAt=Instant.now();
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public int getStockQuantity() {
		return stockQuantity;
	}

	public void setStockQuantity(int stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}


	public Instant getUpdatedAt() {
		return updatedAt;
	}

	
	
	
	

}
