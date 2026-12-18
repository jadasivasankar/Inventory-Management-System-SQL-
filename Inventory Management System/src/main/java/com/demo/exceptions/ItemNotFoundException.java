package com.demo.exceptions;

public class ItemNotFoundException extends InventoryException {
	public ItemNotFoundException(String msg) {
		super(msg);
	}
}