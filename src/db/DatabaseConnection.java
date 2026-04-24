package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    // private static final String USER = "root";
    // private static final String PASSWORD = "Prateek1234@+"; // Change this
    // Safe tarika
    static String URL = "jdbc:mysql://localhost:3306/library_db";
    static String USER = "root";
    static String PASSWORD = System.getenv("DB_PASSWORD"); // Environment variable

    private static Connection connection = null;

    // Private constructor - Singleton Pattern
    private DatabaseConnection() {
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Database Connected Successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("❌ Connection Failed: " + e.getMessage());
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✅ Database Connection Closed.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error closing connection: " + e.getMessage());
        }
    }
}
