package com.demo.service;

import com.demo.dao.UserDao;
import com.demo.dao.UserDaoImpl;
import com.demo.exceptions.DuplicateEmailException;
import com.demo.exceptions.InvalidCredentialsException;
import com.demo.exceptions.InventoryException;
import com.demo.model.User;

public class UserServiceImpl implements UserService {

	private UserDao dao = new UserDaoImpl();

	@Override
	public void register(User u) throws InventoryException {
		validate(u);
		try {
			if (dao.findByEmail(u.getEmail()) != null) {
				throw new DuplicateEmailException("Email is already registered");
			}
			dao.register(u);
		} catch (InventoryException e) {
			throw e;
		} catch (Exception e) {
			throw new InventoryException("Registration failed", e);
		}
	}

	@Override
	public User login(String email, String password) throws InventoryException {
		if (email == null || password == null || email.isBlank() || password.isBlank()) {
			throw new InvalidCredentialsException("Please enter email and password");
		}
		try {
			User u = dao.findByEmail(email.trim());
			if (u == null || !u.getPassword().equals(password)) {
				throw new InvalidCredentialsException("Invalid email or password");
			}
			return u;
		} catch (InventoryException e) {
			throw e;
		} catch (Exception e) {
			throw new InventoryException("Login failed", e);
		}
	}

	private void validate(User u) throws InventoryException {
		if (u.getFullname() == null || u.getFullname().trim().length() < 3) {
			throw new InventoryException("Full name should be at least 3 characters");
		}
		if (u.getEmail() == null || !u.getEmail().matches("[A-Za-z0-9+._-]+@[A-Za-z0-9.-]+")) {
			throw new InventoryException("Please enter a valid email");
		}
		if (u.getPassword() == null || u.getPassword().length() < 8) {
			throw new InventoryException("Password must have minimum 8 characters");
		}
		if (u.getContact() == null || !u.getContact().matches("[6-9][0-9]{9}")) {
			throw new InventoryException("Contact must be a valid 10-digit number");
		}
	}
}