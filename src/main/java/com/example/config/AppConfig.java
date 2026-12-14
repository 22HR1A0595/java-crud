package com.example.config;

import com.example.controller.EmployeeController;
import com.example.repository.EmployeeRepository;
import com.example.service.EmployeeService;

public class AppConfig {

    public static EmployeeController getEmployeeController() {

        EmployeeRepository repository = new EmployeeRepository();

        EmployeeService service = new EmployeeService(repository);

        EmployeeController controller = new EmployeeController(service);

        return controller;
    }
}


package main.java

public class Main{
    public static void main(String[] args){
        
    }
}