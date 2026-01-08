package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLWarning;

public class DBConnection {
   private static final String URL = "jdbc:mysql://localhost:3306/authdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";     // change if needed
    private static final String PASSWORD = "Mansi@2005"; // change if needed

    // THIS is the method your servlet calls
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found", e);
        }
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        SQLWarning warning = con.getWarnings();
        if (warning != null) {
            System.out.println("SQL Warning: " + warning.getMessage());
        }
        return con;
    }
}
