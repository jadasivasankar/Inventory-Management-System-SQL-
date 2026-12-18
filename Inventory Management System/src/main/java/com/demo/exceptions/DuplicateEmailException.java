package com.demo.exceptions;

public class DuplicateEmailException extends InventoryException {
	public DuplicateEmailException(String msg) {
		super(msg);
	}
}