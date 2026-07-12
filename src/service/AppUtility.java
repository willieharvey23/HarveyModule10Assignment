package service;

import java.text.NumberFormat;

// Utility class that stores static helper methods for the application.
public final class AppUtility {

    // Private constructor prevents objects from being created from this utility class.
    private AppUtility() {
    }

    // Static method that formats money values in a clean way.
    public static String formatMoney(double amount) {
        return NumberFormat.getCurrencyInstance().format(amount);
    }

    // Static method that checks if a text value is a positive whole number.
    public static boolean isPositiveInteger(String text) {
        try {
            int value = Integer.parseInt(text.trim());
            return value > 0;
        } catch (NumberFormatException error) {
            return false;
        }
    }
}