package com.demo.dao;

import java.util.List;

import com.demo.model.Item;

public interface ItemDao {
	boolean addItem(Item item) throws Exception;

	List<Item> getAllItems() throws Exception;

	Item getItemById(int id) throws Exception;

	boolean updateItem(Item item) throws Exception;

	boolean deleteItem(int id) throws Exception;

	boolean isNameExists(String name, int excludeId) throws Exception;
}