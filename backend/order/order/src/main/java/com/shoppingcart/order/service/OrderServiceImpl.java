package com.shoppingcart.order.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shoppingcart.order.client.ProductFeignClient;
import com.shoppingcart.order.dao.OrderRespository;
import com.shoppingcart.order.model.Order;
import com.shoppingcart.order.model.OrderInput;
import com.shoppingcart.order.model.OrderProductQuantity;
import com.shoppingcart.order.model.Product;
@Service
public class OrderServiceImpl implements OrderService {
	
	@Autowired
	private OrderRespository orderRespository;
	
	@Autowired
	private ProductFeignClient client;
	
	private static final String orderPlaced = "Placed";

	@Override
	public void placeOrder(OrderInput orderInput) throws Exception {
		// TODO Auto-generated method stub
		List<OrderProductQuantity> productQuantityList = orderInput.getOrderProductQuantityList();
		for(OrderProductQuantity o: productQuantityList) {
			Order order = new Order();
			order.setAddress(orderInput.getAddress());
			order.setUserEmail(orderInput.getUserEmail());
			order.setPhoneNumber(orderInput.getPhoneNumber());
			order.setOrderStatus(orderPlaced);
			order.setOrderAmount(client.getProductById(o.getProductId()).get().getProductPrice() * o.getQuantity());
			order.setProduct(client.getProductById(o.getProductId()).get());
			orderRespository.save(order);			
			
		}
		
		
	}

	

}
