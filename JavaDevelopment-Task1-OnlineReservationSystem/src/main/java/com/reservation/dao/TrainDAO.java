package com.reservation.dao;

import com.reservation.database.DatabaseConnection;
import com.reservation.model.Train;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data access object for train-related database operations.
 */
public class TrainDAO {

    /**
     * Retrieves a train by its train number.
     *
     * @param trainNumber the train number to search for
     * @return a Train object if found, or null if not found
     */
    public Train getTrainByNumber(int trainNumber) {
        String sql = "SELECT train_number, train_name, source, destination FROM trains WHERE train_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            if (conn == null) {
                return null;
            }
            ps.setInt(1, trainNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Train(
                            rs.getInt("train_number"),
                            rs.getString("train_name"),
                            rs.getString("source"),
                            rs.getString("destination"));
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving train: " + e.getMessage());
            return null;
        }
    }

    /**
     * Retrieves all trains from the database.
     *
     * @return a list of Train objects, empty list if none
     */
    public List<Train> getAllTrains() {
        List<Train> trains = new ArrayList<>();
        String sql = "SELECT train_number, train_name, source, destination FROM trains ORDER BY train_number";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            if (conn == null) {
                return trains;
            }
            while (rs.next()) {
                Train t = new Train(
                        rs.getInt("train_number"),
                        rs.getString("train_name"),
                        rs.getString("source"),
                        rs.getString("destination"));
                trains.add(t);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving trains: " + e.getMessage());
        }
        return trains;
    }
}
