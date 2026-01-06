package com.shoppingcart.product.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.shoppingcart.product.model.Cart;

@FeignClient("CART")
public interface CartFeignClient {
	@GetMapping("/getCartDetails")
	public List<Cart> getCartDetails(@RequestParam String userEmail);
}
