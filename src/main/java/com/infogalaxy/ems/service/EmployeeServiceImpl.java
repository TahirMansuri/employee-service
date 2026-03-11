package com.infogalaxy.ems.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.infogalaxy.ems.exception.EmployeeNotFoundException;
import com.infogalaxy.ems.model.Employee;
import com.sun.source.tree.ThrowTree;
@Service
public class EmployeeServiceImpl implements EmployeeService{

	private final Map<Long, Employee> store = new HashMap<Long, Employee>();
	private final AtomicLong idGenerator = new AtomicLong(1);
	
	private Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);
	
	@Value("${spring.profiles.active:default}")
	private String activeProfile;
	
	@Override
	public Employee create(Employee employee) {
		logger.info("Active Profile:{}",activeProfile);
		Long id = idGenerator.getAndIncrement();
		
		employee.setId(id);
		
		logger.info("Employee Data : id:{}, name:{}, department:{}, email:{}",
				employee.getId(), employee.getName(), employee.getDepartment(), employee.getEmail());
		
		if(employee.getDateOfJoining()==null) {
			employee.setDateOfJoining(LocalDate.now());
			logger.debug("dateOfJoining not defined, default assigning");
		}
		
		store.put(id, employee);
		logger.info("Employee created with id:{}",id);
		return employee;
	}

	@Override
	public Employee getById(Long id) {
		Employee employee = store.get(id);
		if(employee == null) {
			logger.warn("Employe not found for id:{}:",id);
			throw new EmployeeNotFoundException(id);
		}
		return employee;
	}

	@Override
	public List<Employee> getAll() {
		return new ArrayList<Employee>(store.values());
	}

	
	
}
