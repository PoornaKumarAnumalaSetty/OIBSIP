package com.reservation.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class to manage SQLite database connections.
 */
public class DatabaseConnection {
    // SQLite database file will be created in the working directory
    private static final String DB_URL = "jdbc:sqlite:reservation.db";

    /**
     * Establishes and returns a Connection to the SQLite database.
     *
     * @return a {@link Connection} if successful, or null if connection failed.
     */
    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(DB_URL);
            // Enable foreign key constraints for this connection (SQLite requires PRAGMA)
            try (var stmt = conn.createStatement()) {
                stmt.execute("PRAGMA foreign_keys = ON");
            } catch (SQLException e) {
                // If enabling foreign keys fails, log but still return the connection
                System.err.println("Warning: could not enable SQLite foreign keys: " + e.getMessage());
            }
            return conn;
        } catch (SQLException e) {
            System.err.println("Unable to connect to SQLite database at " + DB_URL);
            e.printStackTrace();
            return null;
        }
    }
}
