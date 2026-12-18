package com.demo.service;

import com.demo.exceptions.InventoryException;
import com.demo.model.User;

public interface UserService {
	void register(User user) throws InventoryException;

	User login(String email, String password) throws InventoryException;
}
