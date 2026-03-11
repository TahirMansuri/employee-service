package com.infogalaxy.ems.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(EmployeeNotFoundException.class)    
	public ResponseEntity<ApiError> employeeNotFoundHandler(
			EmployeeNotFoundException employeeNotFoundException, HttpServletRequest request) {
		ApiError error = new ApiError(HttpStatus.NOT_FOUND.value(), 
				HttpStatus.NOT_FOUND.getReasonPhrase(), employeeNotFoundException.getMessage(),
				request.getRequestURI());
		
		return new ResponseEntity<ApiError>(error,HttpStatus.NOT_FOUND);
	}
    
	@ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> genericExceptionHandler(Exception ex, HttpServletRequest request) {
    	ApiError error = new ApiError(HttpStatus.INTERNAL_SERVER_ERROR.value(), 
    			"Internal Server Error", "Unexpected Error Occured",request.getRequestURI());
    	
    	return new ResponseEntity<ApiError>(error,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
