
package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "2005";

    public static Connection getConnection() {
        try {
            Connection connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
            System.out.println("Database connected successfully");
            return connection;
        } catch (SQLException e) {
            System.out.println("Failed to connect to database");
            e.printStackTrace();

            return null;
        }
    }
}
