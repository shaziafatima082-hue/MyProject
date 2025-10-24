package com.dictionary.dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;

public class DBConnectionManager {
	

    private static final Logger LOGGER = Logger.getLogger(DBConnectionManager.class.getName());
    private static DBConnectionManager INSTANCE;

    private static final String URL = "jdbc:mysql://localhost:3306/pattern_dictionary?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    // Singleton pattern: private constructor
    private DBConnectionManager() {
        try {
            Class.forName(DRIVER);
            LOGGER.info("Driver loaded");
            initializeDatabase(); // initialize tables
            LOGGER.info("Database pattern initialized");
        } catch (Exception e) {
            LOGGER.severe("Initialization failed: " + e.getMessage());
        }
    }

    // Return the singleton instance
    public static synchronized DBConnectionManager getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new DBConnectionManager();
        }
        return INSTANCE;
    }

    // Get a new database connection
    public Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            LOGGER.info("Connection established");
            return conn;
        } catch (SQLException e) {
            LOGGER.severe("Connection failed: " + e.getMessage());
            return null;
        }
    }

    // Initialize tables
    private void initializeDatabase() {
        String createTablePattern = ""
            + "CREATE TABLE IF NOT EXISTS Pattern ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "name VARCHAR(50) NOT NULL UNIQUE, "
            + "description TEXT"
            + ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;";

        try (Connection conn = this.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(createTablePattern);
            LOGGER.info("Pattern table created or already exists");

        } catch (SQLException e) {
            e.printStackTrace();
            LOGGER.severe("Error creating Pattern table: " + e.getMessage());
        }
    }
}
