package _27088.Q1;

import java.util.*;
import java.time.LocalDate;

/**
 * Main class to demonstrate the complete stock management system
 * Includes user input with validation and error handling
 * Student ID: 27088
 * Project: MushimireVictor
 */
public class Main {
    public static void main(String[] args) {
        // Using automatic resource management for Scanner (fixes the warning)
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("27088 - 🏪 WELCOME TO STOCK MANAGEMENT SYSTEM 🏪");
            System.out.println("27088 - Student: Mushimire Victor");  // Fixed typo
            System.out.println("27088 - Please enter the following information:\n");

            // Collect all required data from user
            StockReport report = collectStockData(scanner);

            // Display all inserted data
            System.out.println("\n" + "=".repeat(60));
            System.out.println("27088 - ALL INSERTED DATA SUMMARY");
            System.out.println("=".repeat(60));

            // Generate final report
            report.generateReport();

        } catch (Exception e) {
            System.out.println("27088 - ❌ Error: " + e.getMessage());
            System.out.println("27088 - Please restart the program and enter valid data.");
        }
    }

    /**
     * Collects all stock data from user with validation
     */
    private static StockReport collectStockData(Scanner scanner) {
        System.out.print("27088 - Enter Product ID: ");
        int id = getValidInt(scanner);

        LocalDate currentDate = LocalDate.now();

        System.out.print("27088 - Enter Warehouse Name: ");
        String warehouseName = scanner.nextLine();

        System.out.print("27088 - Enter Location: ");
        String location = scanner.nextLine();

        System.out.print("27088 - Enter Contact Number (10 digits): ");
        String contactNumber = getValidPhone(scanner);

        System.out.print("27088 - Enter Category Name: ");
        String categoryName = scanner.nextLine();

        System.out.print("27088 - Enter Category Code (alphanumeric, min 3 chars): ");
        String categoryCode = getValidCategoryCode(scanner);

        System.out.print("27088 - Enter Supplier Name: ");
        String supplierName = scanner.nextLine();

        System.out.print("27088 - Enter Supplier Email: ");
        String supplierEmail = getValidEmail(scanner);

        System.out.print("27088 - Enter Supplier Phone (10 digits): ");
        String supplierPhone = getValidPhone(scanner);

        System.out.print("27088 - Enter Product Name: ");
        String productName = scanner.nextLine();

        System.out.print("27088 - Enter Unit Price: $");
        double unitPrice = getValidDouble(scanner);

        System.out.print("27088 - Enter Stock Limit: ");
        int stockLimit = getValidInt(scanner);

        System.out.print("27088 - Enter Quantity Available: ");
        int quantityAvailable = getValidInt(scanner);

        System.out.print("27088 - Enter Reorder Level: ");
        int reorderLevel = getValidInt(scanner);

        System.out.print("27088 - Enter Purchase Date (YYYY-MM-DD): ");
        LocalDate purchaseDate = getValidDate(scanner);

        System.out.print("27088 - Enter Purchased Quantity: ");
        int purchasedQuantity = getValidInt(scanner);

        System.out.print("27088 - Enter Purchase Supplier Name: ");
        String purchaseSupplierName = scanner.nextLine();

        System.out.print("27088 - Enter Sale Date (YYYY-MM-DD): ");
        LocalDate saleDate = getValidDate(scanner);

        System.out.print("27088 - Enter Sold Quantity: ");
        int soldQuantity = getValidInt(scanner);

        System.out.print("27088 - Enter Customer Name: ");
        String customerName = scanner.nextLine();

        System.out.print("27088 - Enter Total Items: ");
        int totalItems = getValidInt(scanner);

        System.out.print("27088 - Enter Stock Value: $");
        double stockValue = getValidDouble(scanner);

        System.out.print("27088 - Enter Report Remarks: ");
        String remarks = scanner.nextLine();

        // Create and return the final StockReport object
        return new StockReport(
                id, currentDate, currentDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName, saleDate,
                soldQuantity, customerName, totalItems, stockValue, currentDate, remarks
        );
    }

    // Validation helper methods
    private static int getValidInt(Scanner scanner) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value < 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.print("27088 - Please enter a valid positive integer: ");
            }
        }
    }

    private static double getValidDouble(Scanner scanner) {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine());
                if (value <= 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.print("27088 - Please enter a valid positive number: ");
            }
        }
    }

    private static String getValidPhone(Scanner scanner) {
        while (true) {
            String phone = scanner.nextLine();
            if (phone.matches("\\d{10}")) {
                return phone;
            }
            System.out.print("27088 - Please enter exactly 10 digits: ");
        }
    }

    private static String getValidEmail(Scanner scanner) {
        while (true) {
            String email = scanner.nextLine();
            if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                return email;
            }
            System.out.print("27088 - Please enter a valid email address: ");
        }
    }

    private static String getValidCategoryCode(Scanner scanner) {
        while (true) {
            String code = scanner.nextLine();
            if (code.length() >= 3 && code.matches("[a-zA-Z0-9]+")) {
                return code;
            }
            System.out.print("27088 - Please enter an alphanumeric code (min 3 characters): ");
        }
    }

    private static LocalDate getValidDate(Scanner scanner) {
        while (true) {
            try {
                return LocalDate.parse(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("27088 - Please enter a valid date (YYYY-MM-DD): ");
            }
        }
    }
}