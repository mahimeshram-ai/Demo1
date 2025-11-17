package com.example.demo.service;

import com.example.demo.entity.Employee;

public interface EmployeeService {

	
	void saveEmployee(Employee employee);
	
	void deleteEmployee(int eId);
	
	void deleteAllEMployee();
	
	Employee getEmployee(int eId);
	
	
	
	
}
