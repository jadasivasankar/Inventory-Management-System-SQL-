package com.demo.service;

import java.util.List;

import com.demo.dao.ItemDao;
import com.demo.dao.ItemDaoImpl;
import com.demo.exceptions.DuplicateItemException;
import com.demo.exceptions.InventoryException;
import com.demo.exceptions.ItemNotFoundException;
import com.demo.model.Item;

public class ItemServiceImpl implements ItemService {

	private ItemDao dao = new ItemDaoImpl();

	@Override
	public void addItem(Item item) throws InventoryException {
		validate(item);
		try {
			if (dao.isNameExists(item.getItemName(), 0)) {
				throw new DuplicateItemException("An item with this name already exists");
			}
			dao.addItem(item);
		} catch (InventoryException e) {
			throw e;
		} catch (Exception e) {
			throw new InventoryException("Unable to add item", e);
		}
	}

	@Override
	public List<Item> getAllItems() throws InventoryException {
		try {
			return dao.getAllItems();
		} catch (Exception e) {
			throw new InventoryException("Unable to fetch items", e);
		}
	}

	@Override
	public Item getItemById(int id) throws InventoryException {
		try {
			Item item = dao.getItemById(id);
			if (item == null) {
				throw new ItemNotFoundException("Item not found");
			}
			return item;
		} catch (InventoryException e) {
			throw e;
		} catch (Exception e) {
			throw new InventoryException("Unable to fetch item", e);
		}
	}

	@Override
	public void updateItem(Item item) throws InventoryException {
		validate(item);
		try {
			if (dao.isNameExists(item.getItemName(), item.getId())) {
				throw new DuplicateItemException("Another item already has this name");
			}
			if (!dao.updateItem(item)) {
				throw new ItemNotFoundException("Item not found");
			}
		} catch (InventoryException e) {
			throw e;
		} catch (Exception e) {
			throw new InventoryException("Update failed", e);
		}
	}

	@Override
	public void deleteItem(int id) throws InventoryException {
		try {
			if (!dao.deleteItem(id)) {
				throw new ItemNotFoundException("Item not found");
			}
		} catch (InventoryException e) {
			throw e;
		} catch (Exception e) {
			throw new InventoryException("Delete failed", e);
		}
	}

	private void validate(Item item) throws InventoryException {
		if (item.getItemName() == null || item.getItemName().trim().isEmpty()) {
			throw new InventoryException("Item name is required");
		}
		item.setItemName(item.getItemName().trim());
		if (item.getQuantity() < 0) {
			throw new InventoryException("Quantity cannot be negative");
		}
		if (!Double.isFinite(item.getPrice()) || item.getPrice() <= 0) {
			throw new InventoryException("Price must be greater than 0");
		}
	}
}