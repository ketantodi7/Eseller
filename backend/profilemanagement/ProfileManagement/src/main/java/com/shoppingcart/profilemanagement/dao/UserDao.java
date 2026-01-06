package com.shoppingcart.profilemanagement.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.shoppingcart.profilemanagement.entity.User;

@Repository
public interface UserDao extends CrudRepository<User, String> {

}
