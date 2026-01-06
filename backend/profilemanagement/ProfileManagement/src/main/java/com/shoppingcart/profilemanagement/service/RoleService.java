package com.shoppingcart.profilemanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shoppingcart.profilemanagement.dao.RoleDAO;
import com.shoppingcart.profilemanagement.entity.Role;

@Service
public class RoleService {
	
	@Autowired
	private RoleDAO roleDao;
	
	public Role createNewRole(Role role) {
		return roleDao.save(role);
		
	}
	
	
}
