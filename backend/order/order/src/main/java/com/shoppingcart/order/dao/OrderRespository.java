package com.shoppingcart.order.dao;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.shoppingcart.order.model.Order;


@Repository
public interface OrderRespository extends MongoRepository<Order, String> {

}
