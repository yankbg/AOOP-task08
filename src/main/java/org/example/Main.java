package org.example;

import java.sql.*;
public class Main {
    public static void main(String[] args) {
        try {
            // Load and register the MySQL JDBC driver class explicitly
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish a connection to the MySQL database at localhost on port 3306
            // Database name: student01, username: root, password: 1234yan#$
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student01",
                    "root",
                    "1234yan#$"
            );
            // Create a statement object to execute SQL queries on the database
            Statement statement = connection.createStatement();
            // Execute a SQL SELECT query to retrieve all records from the student_info table
            ResultSet resultSet = statement.executeQuery("SELECT * FROM student_info");
            // Iterate through the result set and print the student_name and student_course columns
            while (resultSet.next()) {
                // Print the student_name and student_course for each record
                System.out.println(resultSet.getString("student_name"));
                System.out.println(resultSet.getString("student_course"));
            }
        } catch (SQLException e) {
            // Handle any SQL exceptions that may occur
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            // Handle the exception if the JDBC driver class is not found
            throw new RuntimeException(e);
        }
    }
}