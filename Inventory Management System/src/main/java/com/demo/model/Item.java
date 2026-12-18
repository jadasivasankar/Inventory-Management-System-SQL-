package com.demo.model;

public class Item {
	private int id;
	private String itemName;
	private int quantity;
	private double price;

	public Item() {
	}

	public Item(String itemName, int quantity, double price) {
		this.itemName = itemName;
		this.quantity = quantity;
		this.price = price;
	}

	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	// Availability is calculated from quantity, so it can never be wrong
	public String getAvailability() {
		if (quantity == 0) {
			return "Out of Stock";
		}
		if (quantity < 10) {
			return "Low Stock";
		}
		return "Available";
	}
}