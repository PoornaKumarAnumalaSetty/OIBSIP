package com.reservation.dao;

import com.reservation.database.DatabaseConnection;
import com.reservation.model.Reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data access object for reservation-related database operations.
 */
public class ReservationDAO {

    /**
     * Inserts a new reservation into the reservations table.
     *
     * @param reservation the reservation to insert
     * @return true if insertion succeeded, false otherwise
     */
    public boolean createReservation(Reservation reservation) {
        String sql = "INSERT INTO reservations (pnr, passenger_name, train_number, train_name, class_type, journey_date, source_station, destination_station, booking_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            if (conn == null) {
                return false;
            }
            ps.setString(1, reservation.getPnr());
            ps.setString(2, reservation.getPassengerName());
            ps.setInt(3, reservation.getTrainNumber());
            ps.setString(4, reservation.getTrainName());
            ps.setString(5, reservation.getClassType());
            ps.setString(6, reservation.getJourneyDate());
            ps.setString(7, reservation.getSourceStation());
            ps.setString(8, reservation.getDestinationStation());
            ps.setString(9, reservation.getBookingTime());

            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            System.err.println("Error creating reservation: " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves a reservation by PNR.
     *
     * @param pnr the PNR to search for
     * @return a Reservation object if found, or null
     */
    public Reservation getReservationByPNR(String pnr) {
        String sql = "SELECT pnr, passenger_name, train_number, train_name, class_type, journey_date, source_station, destination_station, booking_time FROM reservations WHERE pnr = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            if (conn == null) {
                return null;
            }
            ps.setString(1, pnr);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Reservation(
                            rs.getString("pnr"),
                            rs.getString("passenger_name"),
                            rs.getInt("train_number"),
                            rs.getString("train_name"),
                            rs.getString("class_type"),
                            rs.getString("journey_date"),
                            rs.getString("source_station"),
                            rs.getString("destination_station"),
                            rs.getString("booking_time"));
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching reservation: " + e.getMessage());
            return null;
        }
    }

    /**
     * Deletes a reservation by PNR.
     *
     * @param pnr the PNR to delete
     * @return true if deletion affected a row, false otherwise
     */
    public boolean cancelReservation(String pnr) {
        String sql = "DELETE FROM reservations WHERE pnr = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            if (conn == null) {
                return false;
            }
            ps.setString(1, pnr);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            System.err.println("Error cancelling reservation: " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves all reservations from the database.
     *
     * @return list of reservations, empty list if none
     */
    public List<Reservation> getAllReservations() {
        List<Reservation> list = new ArrayList<>();
        String sql = "SELECT pnr, passenger_name, train_number, train_name, class_type, journey_date, source_station, destination_station, booking_time FROM reservations ORDER BY booking_time";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            if (conn == null) {
                return list;
            }
            while (rs.next()) {
                Reservation r = new Reservation(
                        rs.getString("pnr"),
                        rs.getString("passenger_name"),
                        rs.getInt("train_number"),
                        rs.getString("train_name"),
                        rs.getString("class_type"),
                        rs.getString("journey_date"),
                        rs.getString("source_station"),
                        rs.getString("destination_station"),
                        rs.getString("booking_time"));
                list.add(r);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving reservations: " + e.getMessage());
        }
        return list;
    }
}
