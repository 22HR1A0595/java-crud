package com.example.service;

import com.example.model.Employee;
import com.example.repository.EmployeeRepository;

public class EmployeeService{
//    private EmployeeRepository employeeRepository = new EmployeeRepository();
    private final EmployeeRepository=employeeRepository;

    public EMployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }
    public Employee CreateEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee getById(int id){
        return employeeRepository.getById(id);
    }

    public List<Employee> FindAll(){
        return employeeRepository.findAll();
    }

    public Employee UpdateEmployee(Employee employee){
        return employeeRepository.update(employee);
    }

    public Employee Delete(int id){
        return employeeRepository.delete(id);
    }
}