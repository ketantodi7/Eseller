package com.shoppingcart.order.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class InvalidOrderException extends Exception {

	public InvalidOrderException() {
		super();
		// TODO Auto-generated constructor stub
	}

	public InvalidOrderException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}
	

}
