package com.shoppingcart.profilemanagement.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.shoppingcart.profilemanagement.entity.Role;

@Repository
public interface RoleDAO extends CrudRepository<Role, String> {

}
