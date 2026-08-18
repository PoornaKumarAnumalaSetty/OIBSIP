package com.reservation;

import java.sql.Connection;

import javax.swing.SwingUtilities;

import com.reservation.database.DatabaseConnection;
import com.reservation.database.DatabaseInitializer;
import com.reservation.ui.LoginFrame;
import com.reservation.model.Train;
import com.reservation.model.User;
import com.reservation.model.Reservation;
import com.reservation.dao.TrainDAO;
import com.reservation.dao.ReservationDAO;

/**
 * Entry point for the Online Reservation System application.
 * Currently prints startup messages and tests the database connection.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Online Reservation System");
        System.out.println("Application Started Successfully");

        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("Database connected successfully!");
                // Initialize schema and sample data
                DatabaseInitializer.initializeDatabase();

                // Database initialized; start the login GUI on the Event Dispatch Thread
                SwingUtilities.invokeLater(() -> {
                    LoginFrame lf = new LoginFrame();
                    lf.setVisible(true);
                });
            } else {
                System.err.println("Failed to establish database connection.");
            }
        } catch (Exception e) {
            System.err.println("Error while testing database connection: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (Exception e) {
                    System.err.println("Error closing database connection: " + e.getMessage());
                }
            }
        }
    }
}
