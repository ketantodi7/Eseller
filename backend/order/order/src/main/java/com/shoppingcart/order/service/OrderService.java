package com.shoppingcart.order.service;

import java.util.List;

import com.shoppingcart.order.model.Order;
import com.shoppingcart.order.model.OrderInput;

public interface OrderService {
void placeOrder(OrderInput orderInput) throws Exception;
	
}
