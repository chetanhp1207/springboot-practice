package com.jsp.springbootcrud.exception;

public class StudentNotFound extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public String getMessage() {
	
		return "Student not found";
	}
 
}
