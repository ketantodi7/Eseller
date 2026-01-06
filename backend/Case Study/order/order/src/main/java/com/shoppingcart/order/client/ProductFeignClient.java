package com.shoppingcart.order.client;

import java.util.Optional;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.shoppingcart.order.model.Product;


@FeignClient("PRODUCT")
public interface ProductFeignClient {
	@GetMapping("/getProduct/{productId}")
	public Optional<Product> getProductById(@PathVariable String productId) throws Exception;
	
}
