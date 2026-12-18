package com.demo.exceptions;

public class InvalidCredentialsException extends InventoryException {
	public InvalidCredentialsException(String msg) {
		super(msg);
	}
}