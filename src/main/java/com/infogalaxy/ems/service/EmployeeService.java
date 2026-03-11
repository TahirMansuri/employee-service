package com.infogalaxy.ems.service;


import java.util.List;

import com.infogalaxy.ems.model.Employee;

public interface EmployeeService {

	Employee create(Employee employee);
	
	Employee getById(Long id);
	
	List<Employee> getAll();
	
}
