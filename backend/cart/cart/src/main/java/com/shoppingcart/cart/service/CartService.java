package com.shoppingcart.cart.service;

import java.util.List;

import com.shoppingcart.cart.model.Cart;

public interface CartService {
Cart addToCart(String productId, String userEmail) throws Exception;
List<Cart> getCartDetails(String userEmail);

}
