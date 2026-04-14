package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("empService")
public class EmployeeService {

	@Autowired
	EmployeeRepo employeeRepo;
	
	public boolean isAddNewEmployee(Employee employee) 
	{
		return employeeRepo.isAddNewEmployee(employee);
	}
	
	public List<Employee> getAllEmployees()
	{
		return employeeRepo.getAllEmployees();
	}
	
	public boolean deleteEmployeeById(int id)
	{
		return employeeRepo.deleteEmployeeById(id);
	}
}
