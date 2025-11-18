package _27088.Q3;

/**
 * Custom exception for tax data validation errors
 * Student ID: 27088
 */
public class TaxDataException extends Exception {
    public TaxDataException(String message) {
        super("27088 - Tax Data Error: " + message);
    }

    public TaxDataException(String message, Throwable cause) {
        super("27088 - Tax Data Error: " + message, cause);
    }
}