package com.itxinfei.taxi.driver.exception;

public class BusinessException extends RuntimeException {
	
	private String message;
	
	public BusinessException(String message) {
		super(message);
		this.message = message;
	}
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
}

