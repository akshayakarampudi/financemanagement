 package com.klu.pfm.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtil {

    // Define the expected date format
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Parse string to LocalDate
    public static LocalDate parse(String dateStr) throws Exception {
        try {
            return LocalDate.parse(dateStr, formatter);
        } catch (DateTimeParseException e) {
            throw new Exception("Invalid date format. Use yyyy-MM-dd: " + dateStr);
        }
    }

    // Format LocalDate to string
    public static String format(LocalDate date) {
        return date.format(formatter);
    }

    // Optional: validate without returning LocalDate
    public static void validate(String dateStr) throws Exception {
        try {
            LocalDate.parse(dateStr, formatter);
        } catch (DateTimeParseException e) {
            throw new Exception("Invalid date format. Use yyyy-MM-dd: " + dateStr);
        }
    }
}