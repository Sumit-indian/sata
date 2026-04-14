import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java
 * Handles JDBC connection to MySQL database.
 * DBMS Lab Experiment No. 11 - Hotel Management System
 */
public class DBConnection {

    // Database credentials - change these to match your MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/hotel_management";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Sumit@123";

    /**
     * Step 1: Register the Driver & Create a Connection
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Register JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }

        // Create and return the connection
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    /**
     * Step 5: Close the connection
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
