package com.reservation.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Reusable validation methods for the application.
 */
public class ValidationUtil {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE; // yyyy-MM-dd

    public static boolean isNotEmpty(String value) {
        return value != null && value.trim().length() > 0;
    }

    public static boolean isValidTrainNumber(String trainNumber) {
        if (trainNumber == null)
            return false;
        String trimmed = trainNumber.trim();
        if (trimmed.length() == 0)
            return false;
        if (!trimmed.matches("\\d+"))
            return false;
        try {
            long v = Long.parseLong(trimmed);
            return v > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidDate(String date) {
        if (date == null)
            return false;
        try {
            LocalDate.parse(date, DATE_FORMAT);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isFutureOrToday(String date) {
        if (!isValidDate(date))
            return false;
        try {
            LocalDate parsed = LocalDate.parse(date, DATE_FORMAT);
            return !parsed.isBefore(LocalDate.now());
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isValidPassengerName(String name) {
        if (!isNotEmpty(name))
            return false;
        String t = name.trim();
        // Allow letters, spaces, dot, apostrophe and hyphen
        return t.matches("[A-Za-z .'\\-]+") && t.matches(".*[A-Za-z].*");
    }

    public static boolean isValidStation(String station) {
        if (!isNotEmpty(station))
            return false;
        String t = station.trim();
        // Allow letters, spaces, dot and hyphen
        return t.matches("[A-Za-z .'-]+") && t.matches(".*[A-Za-z].*");
    }

    public static boolean areStationsDifferent(String source, String destination) {
        if (!isValidStation(source) || !isValidStation(destination))
            return false;
        return !source.trim().equalsIgnoreCase(destination.trim());
    }

    public static boolean isValidClassType(String classType) {
        if (classType == null)
            return false;
        switch (classType) {
            case "General":
            case "Sleeper":
            case "AC 3 Tier":
            case "AC 2 Tier":
            case "AC First Class":
                return true;
            default:
                return false;
        }
    }

    public static boolean isValidPNR(String pnr) {
        if (pnr == null)
            return false;
        return pnr.matches("\\d{10}");
    }
}
