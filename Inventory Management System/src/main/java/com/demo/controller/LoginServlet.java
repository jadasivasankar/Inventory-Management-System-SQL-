package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.exceptions.InvalidCredentialsException;
import com.demo.exceptions.InventoryException;
import com.demo.model.User;
import com.demo.service.UserService;
import com.demo.service.UserServiceImpl;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	private UserService service;

	@Override
	public void init() {
		service = new UserServiceImpl();
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		try {
			User user = service.login(request.getParameter("email"), request.getParameter("password"));

			// prevent session fixation
			HttpSession oldSession = request.getSession(false);
			if (oldSession != null) {
				oldSession.invalidate();
			}

			HttpSession session = request.getSession(true);
			session.setAttribute("userId", user.getId());
			session.setAttribute("fullname", user.getFullname());
			session.setAttribute("role", user.getRole());

			if ("ADMIN".equals(user.getRole())) {
				response.sendRedirect(request.getContextPath() + "/items/dashboard");
			} else {
				response.sendRedirect(request.getContextPath() + "/items/view");
			}

		} catch (InvalidCredentialsException e) {
			request.setAttribute("error", e.getMessage());
			request.getRequestDispatcher("/login.jsp").forward(request, response);

		} catch (InventoryException e) {
			getServletContext().log("Login error", e);
			request.setAttribute("error", "Unable to login. Please try again.");
			request.getRequestDispatcher("/login.jsp").forward(request, response);
		}
	}
}