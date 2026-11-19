package com.service.product_service.controller;

import java.net.URI;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.service.product_service.dto.PageResponse;
import com.service.product_service.dto.ProductRequest;
import com.service.product_service.dto.ProductResponse;
import com.service.product_service.dto.StockRequest;
import com.service.product_service.service.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
  public class ProductController {
	
 private final ProductService service;

 public ProductController(ProductService service) {
	this.service = service;
 }
 @PostMapping("/{id}/reduce-stock")
 public ProductResponse reduceStock(@PathVariable Long id, @Valid @RequestBody StockRequest req) {
	 return service.reduceStock(id, req.quantity());
 }
 @PostMapping("/{id}/restore-stock")
 public ProductResponse restoreStock(@PathVariable Long id, @Valid @RequestBody StockRequest req) {
	 return service.restoreStock(id, req.quantity());
 }
 
 @GetMapping
 public PageResponse<ProductResponse>list(
	 @RequestParam(required=false) String name,
	 @RequestParam(required=false) String category,
	 @PageableDefault(size=10, sort="id") Pageable pageble){
		 return service.search(name, category, pageble);
	 }
 
 @GetMapping("/{id}")
 public ProductResponse get(@PathVariable Long id) {
	 return service.getById(id);
	 
	 
 }
 @PostMapping
 public ResponseEntity<ProductResponse>create(@Valid @RequestBody ProductRequest req){
	 ProductResponse saved=service.create(req);
	 return ResponseEntity.created(URI.create("/api/products/"+saved.id())).body(saved);
 }
 @PutMapping("/{id}")
 public ProductResponse update(@PathVariable Long id, @Valid @RequestBody ProductRequest req) {
	 return service.update(id, req);
 }
 @DeleteMapping("/{id}")
 public ResponseEntity<Void>delete(@PathVariable Long id){
	 service.delete(id);
	 return ResponseEntity.noContent().build();
 }
 
 
 
 

}
