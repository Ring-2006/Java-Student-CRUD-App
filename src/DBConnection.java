/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ring08
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Database URL: jdbc:mysql://hostname:port/databaseName
    private static final String URL = "jdbc:mysql://localhost:3306/StudentDB";
    
    // Default MySQL username is usually 'root'
    private static final String USER = "root"; 
    
    // IMPORTANT: Change this to the password you created when installing MySQL!
    private static final String PASSWORD = "Ring2006@"; 

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Establish the connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connection successful!");
        } catch (SQLException e) {
            System.out.println("Failed to connect to the database.");
            e.printStackTrace();
        }
        return connection;
    }
}
