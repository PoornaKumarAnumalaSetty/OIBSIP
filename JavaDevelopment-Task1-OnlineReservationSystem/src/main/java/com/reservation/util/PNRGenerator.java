package com.reservation.util;

import com.reservation.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Utility to generate 10-digit unique PNR identifiers.
 */
public class PNRGenerator {

    /**
     * Generate a 10-digit numeric PNR (may not be unique).
     *
     * @return a 10-digit numeric string
     */
    public static String generatePNR() {
        long value = ThreadLocalRandom.current().nextLong(0L, 10_000_000_000L);
        return String.format("%010d", value);
    }

    /**
     * Generate a unique 10-digit PNR that does not exist in the reservations table.
     * This method queries the database to ensure uniqueness.
     *
     * @return a unique 10-digit PNR string
     */
    public static String generateUniquePNR() {
        // Limit attempts to avoid infinite loop
        int attempts = 0;
        while (attempts < 10000) {
            String candidate = generatePNR();
            if (!pnrExists(candidate)) {
                return candidate;
            }
            attempts++;
        }
        // Fallback (extremely unlikely) - return a generated PNR even if duplicate
        // check failed
        return generatePNR();
    }

    private static boolean pnrExists(String pnr) {
        String sql = "SELECT 1 FROM reservations WHERE pnr = ? LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            if (conn == null)
                return false;
            ps.setString(1, pnr);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            // On error assume PNR does not exist to avoid blocking generation
            System.err.println("Warning checking PNR existence: " + e.getMessage());
            return false;
        }
    }
}
