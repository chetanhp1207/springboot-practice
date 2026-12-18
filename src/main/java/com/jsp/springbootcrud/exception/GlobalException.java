package com.jsp.springbootcrud.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
	@ExceptionHandler(StudentNotFound.class)
	public String snf(StudentNotFound s) {
		return s.getMessage();
	}
	
	
	 @ExceptionHandler(MethodArgumentNotValidException.class)
	    public Map<String, String> methodArgumentNotValidException(
	            MethodArgumentNotValidException e) {

	        Map<String, String> errors = new HashMap<>();

	        e.getBindingResult().getFieldErrors().forEach(error -> {
	            errors.put(error.getField(), error.getDefaultMessage());
	        });

	        return errors;
}
}