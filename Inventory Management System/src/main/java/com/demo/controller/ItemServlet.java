package com.demo.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.exceptions.InventoryException;
import com.demo.model.Item;
import com.demo.service.ItemService;
import com.demo.service.ItemServiceImpl;

@WebServlet("/items/*")
public class ItemServlet extends HttpServlet {

	private ItemService service;

	@Override
	public void init() {
		service = new ItemServiceImpl();
	}

	private boolean isAdmin(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		return session != null && "ADMIN".equals(session.getAttribute("role"));
	}

	private void show(String page, HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/" + page).forward(request, response);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = String.valueOf(request.getPathInfo());

		// only /view is open to normal users
		if (!"/view".equals(action) && !isAdmin(request)) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN);
			return;
		}

		try {
			switch (action) {
			case "/view":
				request.setAttribute("items", service.getAllItems());
				show("user-items.jsp", request, response);
				break;

			case "/dashboard":
				List<Item> items = service.getAllItems();
				int available = 0, low = 0, out = 0;
				for (Item i : items) {
					if (i.getQuantity() == 0) out++;
					else if (i.getQuantity() < 10) low++;
					else available++;
				}
				request.setAttribute("totalItems", items.size());
				request.setAttribute("available", available);
				request.setAttribute("lowStock", low);
				request.setAttribute("outOfStock", out);
				show("dashboard.jsp", request, response);
				break;

			case "/list":
				request.setAttribute("items", service.getAllItems());
				show("item-list.jsp", request, response);
				break;

			case "/new":
				show("item-form.jsp", request, response);
				break;

			case "/edit":
				int id = Integer.parseInt(request.getParameter("id"));
				request.setAttribute("item", service.getItemById(id));
				show("item-form.jsp", request, response);
				break;

			default:
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
			}
		} catch (NumberFormatException e) {
			request.setAttribute("error", "Invalid item ID");
			show("error.jsp", request, response);
		} catch (InventoryException e) {
			getServletContext().log("Item GET error", e);
			request.setAttribute("error", e.getMessage());
			show("error.jsp", request, response);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		if (!isAdmin(request)) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN);
			return;
		}

		String action = String.valueOf(request.getPathInfo());

		try {
			switch (action) {
			case "/create":
				service.addItem(readItem(request));
				break;

			case "/update":
				Item item = readItem(request);
				item.setId(Integer.parseInt(request.getParameter("id")));
				service.updateItem(item);
				break;

			case "/delete":
				service.deleteItem(Integer.parseInt(request.getParameter("id")));
				break;

			default:
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}
			response.sendRedirect(request.getContextPath() + "/items/list");

		} catch (NumberFormatException e) {
			request.setAttribute("error", "Please enter valid numbers");
			show("error.jsp", request, response);
		} catch (InventoryException e) {
			getServletContext().log("Item POST error", e);
			request.setAttribute("error", e.getMessage());
			show("error.jsp", request, response);
		}
	}

	private Item readItem(HttpServletRequest request) {
		return new Item(request.getParameter("itemName"),
				Integer.parseInt(request.getParameter("quantity")),
				Double.parseDouble(request.getParameter("price")));
	}
}