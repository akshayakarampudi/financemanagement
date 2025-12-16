 package com.klu.pfm.util;

import com.klu.pfm.exception.InvalidCurrencyException;

public class CurrencyValidator {

    // Validate a double amount
    public static void validate(double amount) throws InvalidCurrencyException {
        if (amount < 0) {
            throw new InvalidCurrencyException("Amount cannot be negative: " + amount);
        }
    }

    // Validate a string input (like user enters "5000" or "50.5")
    public static double parseAndValidate(String amountStr) throws InvalidCurrencyException {
        try {
            double amount = Double.parseDouble(amountStr); // Convert string to double
            validate(amount); // Check if positive
            return amount;
        } catch (NumberFormatException e) {
            throw new InvalidCurrencyException("Invalid number format: " + amountStr);
        }
    }
}