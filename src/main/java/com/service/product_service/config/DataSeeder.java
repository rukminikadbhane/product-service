package com.service.product_service.config;


import java.math.BigDecimal;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.service.product_service.entity.Product;
import com.service.product_service.repository.ProductRepository;

@Configuration
public class DataSeeder {
	@Bean
	CommandLineRunner seedProducts(ProductRepository repo) {
		return args->{
			if(repo.count()>0) {
				return;
			}
			repo.saveAll(List.of(
					product("iPhone 15","128GB BLACK","69999.00",35,"Moblies"),
					product("Samsumg Galaxy S24","256GB grey","74999.00",18,"Mobiles"),
					product("OnePlus 12","256GB green","64999.00",30,"Mobiles"),
					product("MacBook Air M3","13 inch, 8GB/256GB","114999.00",10,"Laptops"),
					product("Dell XPS 13","16GB/512GB","129999.00",8,"Laptops"),
					product("HP Pavilion 15","i5 16GB/512GB","69999.00",15,"Laptops"),
					product("Sony WH-1000XM5","Noise cancelling headphones","29999.00",40,"Audio"),
					product("Boat Airdopes 141","true wireless earbugs","1499.00",120,"Audio"),
					product("JBL Flip 6","Portable Blutooth speaker","9999.00",55,"Audio"),
					product("Logitech MX Master 3S","Wireless mouse","9995.00",35,"Accessories"),
					product("Keychron K2","Machanical KeyBoard","8499.00",22,"Accessories"),
					product("Samsumg 27 inch Monitor","4K UHD display","24999.0",12,"Moniotrs")
					
					));
		};
	}
	private Product product(String name,String description, String price, int stock, String category) {
		Product p=new Product();
		p.setName(name);
		p.setDescription(description);
		p.setPrice(new BigDecimal(price));
		p.setStockQuantity(stock);
		p.setCategory(category);
		return p;
	}

	
}
