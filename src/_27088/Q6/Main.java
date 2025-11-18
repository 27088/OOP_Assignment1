package _27088.Q6;

import java.util.*;
import java.time.LocalDate;

/**
 * Main class for RSSB Payroll Management System
 * Student ID: 27088
 * Project: MushimireVictor
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("27088 - 💰 RSSB PAYROLL MANAGEMENT SYSTEM 💰");
            System.out.println("27088 - Student: Mushimire Victor");
            System.out.println("27088 - Please enter payroll details:\n");

            Payslip payslip = collectPayrollData(scanner);

            System.out.println("\n" + "=".repeat(60));
            System.out.println("27088 - PAYSLIP GENERATION");
            System.out.println("=".repeat(60));

            payslip.generatePayslip();

        } catch (Exception e) {
            System.out.println("27088 - ❌ Error: " + e.getMessage());
            System.out.println("27088 - Please restart and enter valid data.");
        }
    }

    private static Payslip collectPayrollData(Scanner scanner) {
        System.out.print("27088 - Enter Payroll ID: ");
        int id = getValidInt(scanner);

        LocalDate currentDate = LocalDate.now();

        // Organization details
        System.out.print("27088 - Enter Organization Name: ");
        String orgName = scanner.nextLine();

        System.out.print("27088 - Enter Organization Code (min 3 chars): ");
        String orgCode = getValidOrgCode(scanner);

        System.out.print("27088 - Enter RSSB Number (8 digits): ");
        String rssbNumber = getValidRssbNumber(scanner);

        System.out.print("27088 - Enter Contact Email: ");
        String contactEmail = getValidEmail(scanner);

        // Department details
        System.out.print("27088 - Enter Department Name: ");
        String deptName = scanner.nextLine();

        System.out.print("27088 - Enter Department Code (min 3 chars): ");
        String deptCode = getValidDeptCode(scanner);

        System.out.print("27088 - Enter Manager Name: ");
        String managerName = scanner.nextLine();

        // Employee details
        System.out.print("27088 - Enter Employee ID (≥1000): ");
        String employeeID = getValidEmployeeID(scanner);

        System.out.print("27088 - Enter Full Name: ");
        String fullName = scanner.nextLine();

        System.out.print("27088 - Enter Position: ");
        String position = scanner.nextLine();

        System.out.print("27088 - Enter Base Salary: $");
        double baseSalary = getValidDouble(scanner);

        System.out.print("27088 - Is RSSB Registered? (true/false): ");
        boolean rssbRegistered = getValidBoolean(scanner);

        // Payroll Period details
        System.out.print("27088 - Enter Month (1-12): ");
        int month = getValidMonth(scanner);

        System.out.print("27088 - Enter Year (≥2000): ");
        int year = getValidYear(scanner);

        // Salary Structure details
        System.out.print("27088 - Enter Basic Pay: $");
        double basicPay = getValidNonNegativeDouble(scanner);

        System.out.print("27088 - Enter Transport Allowance: $");
        double transportAllowance = getValidNonNegativeDouble(scanner);

        System.out.print("27088 - Enter Housing Allowance: $");
        double housingAllowance = getValidNonNegativeDouble(scanner);

        // Deduction details
        System.out.print("27088 - Enter RSSB Contribution (0 for auto-calculation): $");
        double rssbContribution = getValidNonNegativeDouble(scanner);

        System.out.print("27088 - Enter PAYE Tax: $");
        double payeTax = getValidNonNegativeDouble(scanner);

        System.out.print("27088 - Enter Loan Deduction: $");
        double loanDeduction = getValidNonNegativeDouble(scanner);

        // Allowance details
        System.out.print("27088 - Enter Overtime Hours: ");
        double overtimeHours = getValidNonNegativeDouble(scanner);

        System.out.print("27088 - Enter Overtime Rate: $");
        double overtimeRate = getValidNonNegativeDouble(scanner);

        System.out.print("27088 - Enter Bonus: $");
        double bonus = getValidNonNegativeDouble(scanner);

        // Payroll calculations (will be recalculated in generatePayslip)
        System.out.print("27088 - Enter Gross Salary: $");
        double grossSalary = getValidNonNegativeDouble(scanner);

        System.out.print("27088 - Enter Total Deductions: $");
        double totalDeductions = getValidNonNegativeDouble(scanner);

        System.out.print("27088 - Enter Net Salary: $");
        double netSalary = getValidNonNegativeDouble(scanner);

        // Payslip details
        System.out.print("27088 - Enter Payslip Number: ");
        String payslipNumber = scanner.nextLine();

        return new Payslip(
                id, currentDate, currentDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, currentDate, currentDate.plusDays(30), basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary, payslipNumber, currentDate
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

    private static double getValidNonNegativeDouble(Scanner scanner) {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine());
                if (value < 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.print("27088 - Please enter a valid non-negative number: ");
            }
        }
    }

    private static String getValidOrgCode(Scanner scanner) {
        while (true) {
            String code = scanner.nextLine();
            if (code.length() >= 3) {
                return code;
            }
            System.out.print("27088 - Please enter at least 3 characters: ");
        }
    }

    private static String getValidRssbNumber(Scanner scanner) {
        while (true) {
            String rssb = scanner.nextLine();
            if (rssb.matches("\\d{8}")) {
                return rssb;
            }
            System.out.print("27088 - Please enter exactly 8 digits: ");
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
            if (code.length() >= 3) {
                return code;
            }
            System.out.print("27088 - Please enter at least 3 characters: ");
        }
    }

    private static String getValidEmployeeID(Scanner scanner) {
        while (true) {
            String id = scanner.nextLine();
            try {
                int idNum = Integer.parseInt(id);
                if (idNum >= 1000) {
                    return id;
                }
            } catch (NumberFormatException e) {
                // Continue to error message
            }
            System.out.print("27088 - Please enter a numeric ID ≥ 1000: ");
        }
    }

    private static boolean getValidBoolean(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("true") || input.equals("false")) {
                return Boolean.parseBoolean(input);
            }
            System.out.print("27088 - Please enter 'true' or 'false': ");
        }
    }

    private static int getValidMonth(Scanner scanner) {
        while (true) {
            int month = getValidInt(scanner);
            if (month >= 1 && month <= 12) {
                return month;
            }
            System.out.print("27088 - Please enter a month between 1 and 12: ");
        }
    }

    private static int getValidYear(Scanner scanner) {
        while (true) {
            int year = getValidInt(scanner);
            if (year >= 2000) {
                return year;
            }
            System.out.print("27088 - Please enter a year ≥ 2000: ");
        }
    }
}