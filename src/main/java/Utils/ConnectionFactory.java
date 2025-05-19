package Utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 * Creates and manages database connections for the entire application.
 * Also provides methods to properly close database resources when done.
 */
public class ConnectionFactory {

    private static final Logger LOGGER = Logger.getLogger(ConnectionFactory.class.getName());
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DBURL = "jdbc:mysql://localhost:3306/orders";
    private static final String USER = "root";
    private static final String PASS = "parola";

    private static ConnectionFactory singleInstance = new ConnectionFactory();
    /**
     * Private constructor to enforce singleton pattern.
     * Loads the JDBC driver during initialization.
     */
    private ConnectionFactory() {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "MySQL JDBC Driver not found!", e);
        }
    }
    /**
     * Creates a new database connection.
     * @return A new Connection object, or null if connection fails
     */
    private Connection createConnection() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(DBURL, USER, PASS);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to create the database connection!", e);
        }
        return connection;
    }
    /**
     * Gets a database connection from the factory.
     * @return A Connection object
     */
    public static Connection getConnection() {
        return singleInstance.createConnection();
    }
    /**
     * Safely closes a Connection resource.
     * @param connection The Connection to close
     */
    public static void close(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Error closing connection", e);
            }
        }
    }
    /**
     * Safely closes a Statement resource.
     * @param statement The Statement to close
     */
    public static void close(Statement statement) {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Error closing statement", e);
            }
        }
    }
    /**
     * Safely closes a ResultSet resource.
     * @param resultSet The ResultSet to close
     */
    public static void close(ResultSet resultSet) {
        if (resultSet != null) {
            try {
                resultSet.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Error closing resultSet", e);
            }
        }
    }
}

