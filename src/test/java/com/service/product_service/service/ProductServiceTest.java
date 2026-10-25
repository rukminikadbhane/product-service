package com.service.product_service.service;


import static org.assertj.core.api.Assertions.assertThat;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import com.service.product_service.dto.PageResponse;
import com.service.product_service.dto.ProductRequest;
import com.service.product_service.dto.ProductResponse;
import com.service.product_service.entity.Product;
import com.service.product_service.exception.ResourceNotFoundException;
import com.service.product_service.repository.ProductRepository;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
	@Mock
	private ProductRepository repo;
	
	@InjectMocks
	private ProductService service;
	
	private final PageRequest pageable=PageRequest.of(0, 10);
	
	private Product product(String name, String category) {
		Product p=new Product();
		p.setName(name);
		p.setDescription("desc");
		p.setPrice(new BigDecimal("100.00"));
		p.setStockQuantity(5);
		p.setCategory(category);
		return p;
	}
	
	private ProductRequest request(String name, String price) {
		return new ProductRequest(name,"desc", new BigDecimal(price), 5, "Mobiles");
		
	}
	@Test
	void create_saveAndReturnsResponse(){
		when(repo.save(any(Product.class))).thenAnswer(inv->inv.getArgument(0));
		
		ProductResponse res=service.create(request("iPhone 15","15000"));
		
		assertThat(res.name()).isEqualTo("iPhone 15");
		assertThat(res.price()).isEqualByComparingTo("15000.00");
		
		
	}
	@Test
	void getById_found_returnsResponse() {
		when(repo.findById(1L)).thenReturn(Optional.of(product("iPhone 15","Mobiles")));
		  
	ProductResponse res=service.getById(1L);
	assertThat(res.name()).isEqualTo("iPhone 15");
	}
	
	@Test
	void getById_notFound_throwsException() {
		when(repo.findById(99L)).thenReturn(Optional.empty());
		
		
		assertThatThrownBy(()->service.getById(99L)).isInstanceOf(ResourceNotFoundException.class)
		.hasMessageContaining("99");
	}
	
	@Test
	void update_changesFields() {
		when(repo.findById(1L)).thenReturn(Optional.of(product("Old","Mobiles")));
		when(repo.save(any(Product.class))).thenAnswer(inv->inv.getArgument(0));
		
		
		ProductResponse res=service.update(1L,  request("New","500.00"));
		  
		
		assertThat(res.name()).isEqualTo("New");
		assertThat(res.price()).isEqualByComparingTo("500.00");
		
	}
	
	@Test
	void delete_existing_callsRepository() {
		Product p=product(" iPhone 15", "Mobiles");
		when(repo.findById(1L)).thenReturn(Optional.of(p));
		
		
		service.delete(1L);
		
		verify(repo).delete(p);
		
	}
	@Test
	void delete_notFound_throwsAndDoesNotDelete() {
		when(repo.findById(99L)).thenReturn(Optional.empty());
		
		assertThatThrownBy(()->service.delete(99L))
		.isInstanceOf(ResourceNotFoundException.class);
		verify(repo, never()).delete(any(Product.class));
		
	}
	@Test
	void search_noFilters_userFindAll() {
		when(repo.findAll(pageable))
		.thenReturn(new PageImpl<>(List.of(product("A","Mobiles")),pageable,1));
				PageResponse<ProductResponse>res=service.search(null, null, pageable);
		 		assertThat(res.totalElements()).isEqualTo(1);
		 		assertThat(res.content()).hasSize(1);
	}
	@Test
	void search_byNameOnly_userNameQuery() {
		when(repo.findByNameContainingIgnoreCase("iph", pageable))
		.thenReturn(new PageImpl<>(List.of(product("iPhone 15", "Mobiles")),pageable,1));
		
		PageResponse<ProductResponse>res=service.search("iph", null, pageable);
		
		assertThat(res.content().get(0).name()).isEqualTo("iPhone 15");
	
	}
	
	@Test
	 void search_byNameAndCategory_usesCombinedQuery() {
		when(repo.findByNameContainingIgnoreCaseAndCategoryIgnoreCase("iph","mobiles", pageable))
		.thenReturn(new PageImpl<>(List.of(product("iPhone 15","Mobiles")),pageable,1));
		
		PageResponse<ProductResponse>res=service.search("iph", "mobiles", pageable);
		
		assertThat(res.totalElements()).isEqualTo(1);
	}
	
	
	
	
}
