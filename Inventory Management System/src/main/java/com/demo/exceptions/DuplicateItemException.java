package com.demo.exceptions;

public class DuplicateItemException extends InventoryException {
	public DuplicateItemException(String msg) {
		super(msg);
	}
}
