package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.exceptions.InventoryException;
import com.demo.model.User;
import com.demo.service.UserService;
import com.demo.service.UserServiceImpl;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

	private UserService service;

	@Override
	public void init() {
		service = new UserServiceImpl();
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");

		User user = new User(req.getParameter("fullname"), req.getParameter("email"),
				req.getParameter("password"), req.getParameter("contact"));

		try {
			service.register(user);
			res.sendRedirect(req.getContextPath() + "/login.jsp?registered=1");
		} catch (InventoryException e) {
			getServletContext().log("Registration failed", e);
			req.setAttribute("error", e.getMessage());
			req.getRequestDispatcher("/register.jsp").forward(req, res);
		}
	}
}