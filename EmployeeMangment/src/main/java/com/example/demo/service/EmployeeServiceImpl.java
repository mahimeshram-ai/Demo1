package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repo.EmployeeRepository;

@Service
public class EmployeeServiceImpl  implements EmployeeService{

	@Autowired
	EmployeeRepository employeeRepository;
	
	
	@Override
	public void saveEmployee(Employee employee) {
		// TODO Auto-generated method stub
		employeeRepository.save(employee);
	}

	@Override
	public void deleteEmployee(int eId) {
		// TODO Auto-generated method stub
		employeeRepository.deleteById(eId);
	}

	@Override
	public void deleteAllEMployee() {
		// TODO Auto-generated method stub
		employeeRepository.deleteAll();
	}

	@Override
	public Employee getEmployee(int eId) {
		// TODO Auto-generated method stub
		return employeeRepository.findById(eId).get();
	}

}
