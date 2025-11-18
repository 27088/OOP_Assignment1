package _27088.Q3;

import java.util.*;
import java.time.LocalDate;

/**
 * Main class for Tax Administration System
 * Student ID: 27088
 * Project: MushimireVictor
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("27088 - 🏛️ WELCOME TO TAX ADMINISTRATION SYSTEM 🏛️");
            System.out.println("27088 - Student: Mushimire Victor");
            System.out.println("27088 - Please enter taxpayer details:\n");

            TaxRecord taxRecord = collectTaxData(scanner);

            System.out.println("\n" + "=".repeat(60));
            System.out.println("27088 - TAX RECORD SUMMARY");
            System.out.println("=".repeat(60));

            taxRecord.generateTaxStatement();

        } catch (TaxDataException e) {
            System.out.println("27088 - ❌ Tax Data Exception: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("27088 - ❌ Error: " + e.getMessage());
            System.out.println("27088 - Please restart and enter valid data.");
        }
    }

    private static TaxRecord collectTaxData(Scanner scanner) throws TaxDataException {
        try {
            System.out.print("27088 - Enter Record ID: ");
            int id = getValidInt(scanner);

            LocalDate currentDate = LocalDate.now();

            // Tax Authority details
            System.out.print("27088 - Enter Tax Authority Name: ");
            String authorityName = scanner.nextLine();

            System.out.print("27088 - Enter Region: ");
            String region = scanner.nextLine();

            System.out.print("27088 - Enter Authority Email: ");
            String authorityEmail = getValidEmail(scanner);

            // Tax Category details
            System.out.print("27088 - Enter Tax Category Name: ");
            String categoryName = scanner.nextLine();

            System.out.print("27088 - Enter Tax Rate (%): ");
            double taxRate = getValidDouble(scanner);

            System.out.print("27088 - Enter Category Code (min 3 chars): ");
            String categoryCode = getValidCategoryCode(scanner);

            // Taxpayer details
            System.out.print("27088 - Enter Taxpayer TIN (9 digits): ");
            String taxpayerTIN = getValidTIN(scanner);

            System.out.print("27088 - Enter Taxpayer Name: ");
            String taxpayerName = scanner.nextLine();

            System.out.print("27088 - Enter Address: ");
            String address = scanner.nextLine();

            // Employer details
            System.out.print("27088 - Enter Employer Name: ");
            String employerName = scanner.nextLine();

            System.out.print("27088 - Enter Employer TIN (9 digits): ");
            String employerTIN = getValidTIN(scanner);

            System.out.print("27088 - Enter Employer Contact (10 digits): ");
            String employerContact = getValidPhone(scanner);

            // Employee details
            System.out.print("27088 - Enter Employee Name: ");
            String employeeName = scanner.nextLine();

            System.out.print("27088 - Enter Annual Salary: $");
            double salary = getValidDouble(scanner);

            System.out.print("27088 - Enter Employee TIN (9 digits): ");
            String employeeTIN = getValidTIN(scanner);

            // Tax Declaration details
            System.out.print("27088 - Enter Declaration Month: ");
            String declarationMonth = scanner.nextLine();

            System.out.print("27088 - Enter Total Income: $");
            double totalIncome = getValidNonNegativeDouble(scanner);

            // Assessment details
            System.out.print("27088 - Enter Assessed Tax: $");
            double assessedTax = getValidNonNegativeDouble(scanner);

            // Payment details
            System.out.print("27088 - Enter Payment Amount: $");
            double paymentAmount = getValidDouble(scanner);

            // Tax Record details
            System.out.print("27088 - Enter Receipt Number: ");
            String receiptNo = scanner.nextLine();

            System.out.print("27088 - Enter Total Tax: $");
            double totalTax = getValidNonNegativeDouble(scanner);

            return new TaxRecord(
                    id, currentDate, currentDate, authorityName, region, authorityEmail,
                    categoryName, taxRate, categoryCode, taxpayerTIN, taxpayerName, address,
                    employerName, employerTIN, employerContact, employeeName, salary, employeeTIN,
                    declarationMonth, totalIncome, currentDate, assessedTax,
                    currentDate, paymentAmount, receiptNo, totalTax
            );

        } catch (IllegalArgumentException e) {
            throw new TaxDataException(e.getMessage());
        }
    }

    // Validation methods
    private static int getValidInt(Scanner scanner) throws TaxDataException {
        try {
            int value = Integer.parseInt(scanner.nextLine());
            if (value <= 0) throw new NumberFormatException();
            return value;
        } catch (NumberFormatException e) {
            throw new TaxDataException("Please enter a valid positive integer");
        }
    }

    private static double getValidDouble(Scanner scanner) throws TaxDataException {
        try {
            double value = Double.parseDouble(scanner.nextLine());
            if (value <= 0) throw new NumberFormatException();
            return value;
        } catch (NumberFormatException e) {
            throw new TaxDataException("Please enter a valid positive number");
        }
    }

    private static double getValidNonNegativeDouble(Scanner scanner) throws TaxDataException {
        try {
            double value = Double.parseDouble(scanner.nextLine());
            if (value < 0) throw new NumberFormatException();
            return value;
        } catch (NumberFormatException e) {
            throw new TaxDataException("Please enter a valid non-negative number");
        }
    }

    private static String getValidEmail(Scanner scanner) throws TaxDataException {
        String email = scanner.nextLine();
        if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            return email;
        }
        throw new TaxDataException("Please enter a valid email address");
    }

    private static String getValidCategoryCode(Scanner scanner) throws TaxDataException {
        String code = scanner.nextLine();
        if (code.length() >= 3) {
            return code;
        }
        throw new TaxDataException("Category code must be at least 3 characters");
    }

    private static String getValidTIN(Scanner scanner) throws TaxDataException {
        String tin = scanner.nextLine();
        if (tin.matches("\\d{9}")) {
            return tin;
        }
        throw new TaxDataException("TIN must be exactly 9 digits");
    }

    private static String getValidPhone(Scanner scanner) throws TaxDataException {
        String phone = scanner.nextLine();
        if (phone.matches("\\d{10}")) {
            return phone;
        }
        throw new TaxDataException("Phone number must be exactly 10 digits");
    }
}