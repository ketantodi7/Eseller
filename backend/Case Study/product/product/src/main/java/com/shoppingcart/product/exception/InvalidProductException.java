package com.shoppingcart.product.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class InvalidProductException extends Exception {
	

	public InvalidProductException() {
		super();
		// TODO Auto-generated constructor stub
	}

	public InvalidProductException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}
	

}
