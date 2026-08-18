package com.reservation.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Initializes the SQLite database schema and inserts default/sample data.
 * Safe to run multiple times.
 */
public class DatabaseInitializer {

    /**
     * Create tables and insert sample data if not present.
     */
    public static void initializeDatabase() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) {
                System.err.println("Cannot initialize database because connection is null.");
                return;
            }

            // Create tables
            try (Statement stmt = conn.createStatement()) {
                // users table
                String usersSql = "CREATE TABLE IF NOT EXISTS users ("
                        + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                        + "username TEXT UNIQUE NOT NULL,"
                        + "password TEXT NOT NULL" + ")";
                stmt.execute(usersSql);

                // trains table
                String trainsSql = "CREATE TABLE IF NOT EXISTS trains ("
                        + "train_number INTEGER PRIMARY KEY,"
                        + "train_name TEXT NOT NULL,"
                        + "source TEXT NOT NULL,"
                        + "destination TEXT NOT NULL" + ")";
                stmt.execute(trainsSql);

                // reservations table
                String reservationsSql = "CREATE TABLE IF NOT EXISTS reservations ("
                        + "pnr TEXT PRIMARY KEY,"
                        + "passenger_name TEXT NOT NULL,"
                        + "train_number INTEGER NOT NULL,"
                        + "train_name TEXT NOT NULL,"
                        + "class_type TEXT NOT NULL,"
                        + "journey_date TEXT NOT NULL,"
                        + "source_station TEXT NOT NULL,"
                        + "destination_station TEXT NOT NULL,"
                        + "booking_time TEXT NOT NULL,"
                        + "FOREIGN KEY(train_number) REFERENCES trains(train_number)"
                        + ")";
                stmt.execute(reservationsSql);
            }

            // Insert default admin user (if not exists)
            String insertUser = "INSERT OR IGNORE INTO users(username, password) VALUES(?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertUser)) {
                ps.setString(1, "admin");
                ps.setString(2, "admin123");
                ps.executeUpdate();
            }

            // Insert sample trains (if not exists)
            String insertTrain = "INSERT OR IGNORE INTO trains(train_number, train_name, source, destination) VALUES(?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertTrain)) {
                ps.setInt(1, 12627);
                ps.setString(2, "Karnataka Express");
                ps.setString(3, "New Delhi");
                ps.setString(4, "Bengaluru");
                ps.executeUpdate();

                ps.setInt(1, 12839);
                ps.setString(2, "Chennai Howrah Mail");
                ps.setString(3, "Chennai");
                ps.setString(4, "Howrah");
                ps.executeUpdate();

                ps.setInt(1, 12759);
                ps.setString(2, "Charminar Express");
                ps.setString(3, "Hyderabad");
                ps.setString(4, "Chennai");
                ps.executeUpdate();

                ps.setInt(1, 12727);
                ps.setString(2, "Godavari Express");
                ps.setString(3, "Visakhapatnam");
                ps.setString(4, "Hyderabad");
                ps.executeUpdate();
            }

            System.out.println("Database initialized successfully!");

        } catch (SQLException e) {
            System.err.println("Error during database initialization: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
