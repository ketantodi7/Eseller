package com.shoppingcart.cart.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shoppingcart.cart.client.ProductFeignClient;
import com.shoppingcart.cart.dao.CartRepository;
import com.shoppingcart.cart.model.Cart;
import com.shoppingcart.cart.model.Product;


@Service
public class CartServiceImpl implements CartService {
	
	@Autowired
	private CartRepository cartRepo;
	
	@Autowired
	private ProductFeignClient client;

	@Override
	public Cart addToCart(String productId, String userEmail) throws Exception {
		// TODO Auto-generated method stub
		Product product = client.getProductById(productId).get();
//		String userEmail = "";
		Cart cart = new Cart();
		cart.setProduct(product);
		cart.setUserEmail(userEmail);
		return cartRepo.save(cart);
		
		
	}

	@Override
	public List<Cart> getCartDetails(String userEmail) {
		// TODO Auto-generated method stub
		
		return cartRepo.findByUserEmail(userEmail);
	}
	
	

	
	
}
