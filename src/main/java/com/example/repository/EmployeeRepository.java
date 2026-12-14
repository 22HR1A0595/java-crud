package com.example.repository;

import com.example.model.Employee;
import com.example.config.DBconnection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Connection;
// import java.util.ArrayList;
// import java.util.List;

public class EmployeeRepository {

    private List<Employee> employees = new ArrayList<>();

    public Employee save(Employee employee) {
    String query= "Insert into Employee(id, name,email,department,salary) values(?,?,?,?,?)";

    try(Connection connection = DBConnection.getConnection()){
        PreparedStatement statement= connection.prepareStatement(query);
        statement.setInt(1,employee.getId());
        statement.setString(2,employee.getName());
        statement.setString(3,employee.getEmail());
        statement.setString(4,employee.getDepartment());
        statement.setDouble(5,employee.getSalary());
        int rowsAffected = statement.executeUpdate();
        if(rowsAffected>0){
            return employee;
        }
    }
    catch(SQLException e){
        e.printStackTrace();
    }
    return null;
    }

    public Employee getById(int id) {
        // for (Employee employee : employees) {
        //     if (employee.getId() == id) {
        //         return employee;
        //     }
        // }
        // return null;

        String sql= "SELECT * from Employee where id=?";
        try(Connection connection=DBConnection.getConnection()){
            PreparedStatement stmt= connection.prepareStatement(sql);
                stmt.setInt(1,id);

            try(ResultSet result= stmt.executeQuery()){
            if(result.next()){
                Employee employee= new Employee(
                result.getInt("id"),
                result.getString("Name"),
                result.getString("Email"),
                result.getString("Department"),
                result.getDouble("Salary")
                );
            
            return employee;
            }
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }


    public List<Employee> findAll() {
        // return employees;
        
        List<Employee> employees = new ArrayList();

        String sql= "Select * from employee";

        try(Connection connection = DBConnection.getConnection()){
            PreparedStatement stmt= connection.prepareStatement();
            result = stmt.executeUpdate();

            while(result){
                Employee emp = new Employee(
                result.getInt("id"),
                result.getString("Name"),
                result.getString("Email"),
                result.getString("Department"),
                result.getDouble("Salary")
                );
            }
            employees.add(emp)
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return employees
    }

    public Employee update(Employee updatedEmployee) {
        // Employee existingEmployee = getById(updatedEmployee.getId());
        // if (existingEmployee == null) {
        //     return null;
        // }
        // existingEmployee.setName(updatedEmployee.getName());
        // existingEmployee.setEmail(updatedEmployee.getEmail());
        // existingEmployee.setDepartment(updatedEmployee.getDepartment());
        // existingEmployee.setSalary(updatedEmployee.getSalary());
        // return existingEmployee;

        String sql ="Update Employee set name=?,email=?, department=?, salary=? where id=?";
       try(Connection connection = DBConnection.getConnection()){
        PreparedStatement statement= connection.prepareStatement(query);
        statement.setInt(1,employee.getId());
        statement.setString(2,employee.getName());
        statement.setString(3,employee.getEmail());
        statement.setString(4,employee.getDepartment());
        statement.setDouble(5,employee.getSalary());
        int rowsAffected = statement.executeUpdate();
        if(rowsAffected>0){
            return employee;
        }
    }
    catch(SQLException e){
        e.printStackTrace();
    }
    return null;
    }

    public Employee delete(int id) {
        Employee employee = getById(id);
        if (employee != null) {
            employees.remove(employee);
            return employee;
        }
        return null;
    }
}
