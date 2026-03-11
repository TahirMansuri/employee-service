package com.infogalaxy.ems.exception;

public class EmployeeNotFoundException extends RuntimeException{

	public EmployeeNotFoundException(Long id) {
		super("Employee Not Found for id:"+id);
	}
	
}
