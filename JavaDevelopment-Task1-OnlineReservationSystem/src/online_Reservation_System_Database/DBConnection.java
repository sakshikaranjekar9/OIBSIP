package online_Reservation_System_Database;

import java.sql.Connection;  
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database URL
    private static final String URL = "jdbc:mysql://localhost:3306/reservation_system";

    // MySQL USERNAME
    private static final String USERNAME = "root";

    // MySQL Password
    private static final String PASSWORD = "Jpatil@123"; 

    // Method to establish database connection
    public static Connection getConnection() {

        Connection connection = null;

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/reservation_system", "root", "Jpatil@123");

            System.out.println("Database Connected Successfully!");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("Failed to connect to database!");
            e.printStackTrace();
        }

        return connection;
    }
}