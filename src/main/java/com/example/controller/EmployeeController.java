package com.example.controller;

import com.example.model.Employee;
import com.example.service.EmployeeService;
import java.util.List;

public class EmployeeController {

	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService){
		this.employeeService=employeeService;
	}

	public Employee createEmployee(Employee employee){
		return employeeService.createEmployee(employee);
	}

	public List<Employee> findAllEmployees(){
		return employeeService.findAll();
	}

	public Employee findEmployeeById(int id){
		return employeeService.getById(id);
	}

	public Employee updateEmployee(Employee employee){
		return employeeService.updateEmployee(employee);
	}

	public void deleteEmployee(int id){
		employeeService.delete(id);
	}
}