package _27088.Q4;

import java.util.*;
import java.time.LocalDate;

/**
 * Main class for Procurement Management System
 * Student ID: 27088
 * Project: MushimireVictor
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("27088 - 🏢 WELCOME TO PROCUREMENT MANAGEMENT SYSTEM 🏢");
            System.out.println("27088 - Student: Mushimire Victor");
            System.out.println("27088 - Please enter procurement details:\n");

            ProcurementReport report = collectProcurementData(scanner);

            // Add some sample invoice amounts for demonstration
            report.addInvoiceAmount(1500.00);
            report.addInvoiceAmount(750.50);

            System.out.println("\n" + "=".repeat(60));
            System.out.println("27088 - PROCUREMENT REPORT SUMMARY");
            System.out.println("=".repeat(60));

            report.generateReport();

        } catch (Exception e) {
            System.out.println("27088 - ❌ Error: " + e.getMessage());
            System.out.println("27088 - Please restart and enter valid data.");
        }
    }

    private static ProcurementReport collectProcurementData(Scanner scanner) {
        System.out.print("27088 - Enter Procurement ID: ");
        int id = getValidInt(scanner);

        LocalDate currentDate = LocalDate.now();

        // Organization details
        System.out.print("27088 - Enter Organization Name: ");
        String orgName = scanner.nextLine();

        System.out.print("27088 - Enter Organization Address: ");
        String address = scanner.nextLine();

        System.out.print("27088 - Enter Organization Email: ");
        String orgEmail = getValidEmail(scanner);

        // Department details
        System.out.print("27088 - Enter Department Name: ");
        String deptName = scanner.nextLine();

        System.out.print("27088 - Enter Department Code (alphanumeric, min 3 chars): ");
        String deptCode = getValidDeptCode(scanner);

        // Supplier details
        System.out.print("27088 - Enter Supplier Name: ");
        String supplierName = scanner.nextLine();

        System.out.print("27088 - Enter Supplier TIN (9 digits): ");
        String supplierTIN = getValidTIN(scanner);

        System.out.print("27088 - Enter Supplier Contact (10 digits): ");
        String supplierContact = getValidPhone(scanner);

        // Product details
        System.out.print("27088 - Enter Product Name: ");
        String productName = scanner.nextLine();

        System.out.print("27088 - Enter Unit Price: $");
        double unitPrice = getValidDouble(scanner);

        System.out.print("27088 - Enter Quantity: ");
        int quantity = getValidNonNegativeInt(scanner);

        // Purchase Order details
        System.out.print("27088 - Enter PO Number: ");
        String poNumber = scanner.nextLine();

        System.out.print("27088 - Enter Total Amount: $");
        double totalAmount = getValidDouble(scanner);

        // Delivery details
        System.out.print("27088 - Enter Delivered By: ");
        String deliveredBy = scanner.nextLine();

        // Inspection details
        System.out.print("27088 - Enter Inspector Name: ");
        String inspectorName = scanner.nextLine();

        System.out.print("27088 - Enter Inspection Status (Passed/Failed): ");
        String inspectionStatus = getValidInspectionStatus(scanner);

        System.out.print("27088 - Enter Inspection Remarks: ");
        String remarks = scanner.nextLine();

        // Invoice details
        System.out.print("27088 - Enter Invoice Number: ");
        String invoiceNo = scanner.nextLine();

        System.out.print("27088 - Enter Invoice Amount: $");
        double invoiceAmount = getValidDouble(scanner);

        // Report details
        System.out.print("27088 - Enter Report Summary: ");
        String summary = scanner.nextLine();

        return new ProcurementReport(
                id, currentDate, currentDate, orgName, address, orgEmail,
                deptName, deptCode, supplierName, supplierTIN, supplierContact,
                productName, unitPrice, quantity, poNumber, currentDate, totalAmount,
                currentDate, deliveredBy, inspectorName, inspectionStatus, remarks,
                invoiceNo, invoiceAmount, currentDate, summary
        );
    }

    // Validation methods
    private static int getValidInt(Scanner scanner) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value <= 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.print("27088 - Please enter a valid positive integer: ");
            }
        }
    }

    private static int getValidNonNegativeInt(Scanner scanner) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value < 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.print("27088 - Please enter a valid non-negative integer: ");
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

    private static String getValidEmail(Scanner scanner) {
        while (true) {
            String email = scanner.nextLine();
            if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                return email;
            }
            System.out.print("27088 - Please enter a valid email address: ");
        }
    }

    private static String getValidDeptCode(Scanner scanner) {
        while (true) {
            String code = scanner.nextLine();
            if (code.length() >= 3 && code.matches("[a-zA-Z0-9]+")) {
                return code;
            }
            System.out.print("27088 - Please enter an alphanumeric code (min 3 characters): ");
        }
    }

    private static String getValidTIN(Scanner scanner) {
        while (true) {
            String tin = scanner.nextLine();
            if (tin.matches("\\d{9}")) {
                return tin;
            }
            System.out.print("27088 - Please enter exactly 9 digits: ");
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

    private static String getValidInspectionStatus(Scanner scanner) {
        while (true) {
            String status = scanner.nextLine();
            if (status.equals("Passed") || status.equals("Failed")) {
                return status;
            }
            System.out.print("27088 - Please enter 'Passed' or 'Failed': ");
        }
    }
}