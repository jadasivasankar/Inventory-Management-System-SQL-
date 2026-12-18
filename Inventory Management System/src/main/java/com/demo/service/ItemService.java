package com.demo.service;

import java.util.List;

import com.demo.exceptions.InventoryException;
import com.demo.model.Item;

public interface ItemService {
	void addItem(Item item) throws InventoryException;

	List<Item> getAllItems() throws InventoryException;

	Item getItemById(int id) throws InventoryException;

	void updateItem(Item item) throws InventoryException;

	void deleteItem(int id) throws InventoryException;
}
