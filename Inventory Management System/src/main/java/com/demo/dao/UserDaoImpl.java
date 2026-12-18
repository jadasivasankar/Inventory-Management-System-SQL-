package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.demo.model.User;
import com.demo.util.DBConnection;

public class UserDaoImpl implements UserDao {

	@Override
	public boolean register(User user) throws Exception {
		String sql = "INSERT INTO users(fullname,email,password,contact,role) VALUES(?,?,?,?,?)";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, user.getFullname());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getContact());
			ps.setString(5, "USER");

			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public User findByEmail(String email) throws Exception {
		String sql = "SELECT * FROM users WHERE email=?";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, email);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					User u = new User();
					u.setId(rs.getInt("id"));
					u.setFullname(rs.getString("fullname"));
					u.setEmail(rs.getString("email"));
					u.setPassword(rs.getString("password"));
					u.setContact(rs.getString("contact"));
					u.setRole(rs.getString("role"));
					return u;
				}
			}
		}
		return null;
	}
}
