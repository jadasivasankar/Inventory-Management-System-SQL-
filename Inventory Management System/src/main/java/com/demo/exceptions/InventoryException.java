package com.demo.exceptions;

public class InventoryException extends Exception {
	public InventoryException(String msg) {
		super(msg);
	}

	public InventoryException(String msg, Throwable cause) {
		super(msg, cause);
	}
}
