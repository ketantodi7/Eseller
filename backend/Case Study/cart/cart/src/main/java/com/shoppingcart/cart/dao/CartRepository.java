package com.shoppingcart.cart.dao;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.shoppingcart.cart.model.Cart;

@Repository
public interface CartRepository extends MongoRepository<Cart, String> {
//    @Query(value="{_id:'?0'}", fields="{'_id': 0}")
//    List<Cart> findAllByCustomerId(String customerId);
    
//    @Query("{ProductId:'?0'}")
//    Cart findproductById(String productId);
//    
//    @Query(value="{Category:'?0'}", fields="{'ProductName' : 1, 'Quantity' : 1}")
//    List<Cart> findAll(String Category);
    
//
//    @Query( fields="{'ProductName' : 1, 'ProductId' : 1, 'Quantity' : 1, 'ProductPrice': 1}")
//    List<Cart> findAll();
List<Cart> findByUserEmail(String userEmail);
}