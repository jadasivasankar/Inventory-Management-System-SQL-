package com.demo.dao;

import com.demo.model.User;

public interface UserDao {
	boolean register(User user) throws Exception;

	User findByEmail(String email) throws Exception;
}
