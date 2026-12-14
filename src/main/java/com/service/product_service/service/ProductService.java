package com.service.product_service.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.service.product_service.dto.PageResponse;
import com.service.product_service.dto.ProductRequest;
import com.service.product_service.dto.ProductResponse;
import com.service.product_service.entity.Product;
import com.service.product_service.exception.InsufficientStockException;
import com.service.product_service.exception.ResourceNotFoundException;
import com.service.product_service.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> search(String name, String category, Pageable pageable) {
        boolean hasName = name != null && !name.isBlank();
        boolean hasCategory = category != null && !category.isBlank();

        Page<Product> page;
        if (hasName && hasCategory) {
            page = repo.findByNameContainingIgnoreCaseAndCategoryIgnoreCase(name, category, pageable);
        } else if (hasName) {
            page = repo.findByNameContainingIgnoreCase(name, pageable);
        } else if (hasCategory) {
            page = repo.findByCategoryIgnoreCase(category, pageable);
        } else {
            page = repo.findAll(pageable);
        }
        return PageResponse.from(page.map(this::toResponse));
    }

    // CACHE: first call reads PostgreSQL and stores the result in Redis under products::<id>
    @Cacheable(cacheNames = "products", key = "#id")
    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {
        return toResponse(find(id));
    }

    @Transactional
    public ProductResponse create(ProductRequest req) {
        Product p = new Product();
        apply(p, req);
        return toResponse(repo.save(p));
    }

    // EVICT: remove the cached copy after any change
    @CacheEvict(cacheNames = "products", key = "#id")
    @Transactional
    public ProductResponse update(Long id, ProductRequest req) {
        Product p = find(id);
        apply(p, req);
        return toResponse(repo.save(p));
    }

    @CacheEvict(cacheNames = "products", key = "#id")
    @Transactional
    public void delete(Long id) {
        repo.delete(find(id));
    }

    @CacheEvict(cacheNames = "products", key = "#id")
    @Transactional
    public ProductResponse reduceStock(Long id, int quantity) {
        Product p = repo.findByIdForUpdate(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
        if (p.getStockQuantity() < quantity) {
            throw new InsufficientStockException("Not enough stock for product " + id
                    + ": available " + p.getStockQuantity() + ", requested " + quantity);
        }
        p.setStockQuantity(p.getStockQuantity() - quantity);
        return toResponse(repo.save(p));
    }

    @CacheEvict(cacheNames = "products", key = "#id")
    @Transactional
    public ProductResponse restoreStock(Long id, int quantity) {
        Product p = repo.findByIdForUpdate(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
        p.setStockQuantity(p.getStockQuantity() + quantity);
        return toResponse(repo.save(p));
    }

    private Product find(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
    }

    private void apply(Product p, ProductRequest r) {
        p.setName(r.name());
        p.setDescription(r.description());
        p.setPrice(r.price());
        p.setStockQuantity(r.stockQuantity());
        p.setCategory(r.category());
    }

    private ProductResponse toResponse(Product p) {
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getStockQuantity(),
                p.getCategory(),
                p.getCreatedAt(),
                p.getUpdatedAt());
    }
}