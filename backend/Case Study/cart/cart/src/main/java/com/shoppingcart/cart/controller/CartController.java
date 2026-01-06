package com.shoppingcart.cart.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shoppingcart.cart.client.ProductFeignClient;
import com.shoppingcart.cart.model.Cart;
import com.shoppingcart.cart.service.CartService;
import com.shoppingcart.cart.service.CartServiceImpl;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class CartController {
	
	@Autowired
	private CartService cartService;
	
	@PostMapping("/addToCart/{productId}")
	public Cart addToCart(@PathVariable String productId, @RequestBody String userEmail) throws Exception {
//		String userEmail = requestBody.get("userEmail");
		return cartService.addToCart(productId,userEmail);
	}
	
	@GetMapping("/getCartDetails")
	public List<Cart> getCartDetails(@RequestParam String userEmail) {
		return cartService.getCartDetails(userEmail);
	}
	
	
	

}
