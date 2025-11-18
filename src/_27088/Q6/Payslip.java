package _27088.Q6;

import java.time.LocalDate;

/**
 * Final Payslip class with formatted payslip generation
 * Student ID: 27088
 */
final class Payslip extends Payroll {
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDate createdDate, LocalDate updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position,
                   double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary,
                   String payslipNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary);
        setPayslipNumber(payslipNumber);
        setIssueDate(issueDate);
    }

    public String getPayslipNumber() { return payslipNumber; }

    public void setPayslipNumber(String payslipNumber) {
        if (payslipNumber == null || payslipNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Payslip number cannot be empty");
        }
        this.payslipNumber = payslipNumber;
    }

    public LocalDate getIssueDate() { return issueDate; }

    public void setIssueDate(LocalDate issueDate) {
        if (issueDate == null) {
            throw new IllegalArgumentException("27088: Issue date cannot be null");
        }
        this.issueDate = issueDate;
    }

    /**
     * Generates formatted payslip with RSSB and PAYE calculations
     */
    public void generatePayslip() {
        double calculatedGross = calculateGrossSalary();
        double calculatedDeductions = calculateTotalDeductions();
        double calculatedNet = calculateNetSalary();

        System.out.println("\n" + "=".repeat(70));
        System.out.println("27088 - 📋 RSSB PAYROLL MANAGEMENT SYSTEM - STUDENT ID: 27088");
        System.out.println("=".repeat(70));

        // Organization and Employee Details
        System.out.println("27088 - Organization: " + getOrgName() + " (" + getOrgCode() + ")");
        System.out.println("27088 - RSSB Number: " + getRssbNumber());
        System.out.println("27088 - Department: " + getDeptName() + " - " + getManagerName());
        System.out.println("27088 - Employee: " + getFullName() + " (" + getEmployeeID() + ")");
        System.out.println("27088 - Position: " + getPosition());
        System.out.println("27088 - Pay Period: " + getMonth() + "/" + getYear());
        System.out.println("27088 - Payslip No: " + payslipNumber);
        System.out.println("27088 - Issue Date: " + issueDate);
        System.out.println("-".repeat(70));

        // Earnings Section
        System.out.println("27088 - EARNINGS:");
        System.out.println("27088 -   Basic Pay: $" + String.format("%.2f", getBasicPay()));
        System.out.println("27088 -   Transport Allowance: $" + String.format("%.2f", getTransportAllowance()));
        System.out.println("27088 -   Housing Allowance: $" + String.format("%.2f", getHousingAllowance()));
        System.out.println("27088 -   Overtime Pay: $" + String.format("%.2f", calculateOvertimePay()));
        System.out.println("27088 -   Bonus: $" + String.format("%.2f", getBonus()));
        System.out.println("27088 -   TOTAL EARNINGS: $" + String.format("%.2f", calculatedGross));
        System.out.println("-".repeat(70));

        // Deductions Section
        System.out.println("27088 - DEDUCTIONS:");
        System.out.println("27088 -   RSSB Contribution (5%): $" + String.format("%.2f", getRssbContribution()));
        System.out.println("27088 -   PAYE Tax: $" + String.format("%.2f", getPayeTax()));
        System.out.println("27088 -   Loan Deduction: $" + String.format("%.2f", getLoanDeduction()));
        System.out.println("27088 -   TOTAL DEDUCTIONS: $" + String.format("%.2f", calculatedDeductions));
        System.out.println("-".repeat(70));

        // Summary Section
        System.out.println("27088 - SUMMARY:");
        System.out.println("27088 -   Gross Salary: $" + String.format("%.2f", calculatedGross));
        System.out.println("27088 -   Total Deductions: $" + String.format("%.2f", calculatedDeductions));
        System.out.println("27088 -   NET SALARY: $" + String.format("%.2f", calculatedNet));
        System.out.println("-".repeat(70));

        // RSSB Compliance
        System.out.println("27088 - RSSB COMPLIANCE:");
        System.out.println("27088 -   RSSB Registered: " + (isRssbRegistered() ? "YES ✅" : "NO ❌"));
        if (isRssbRegistered()) {
            System.out.println("27088 -   Contribution Rate: 5% of Basic Pay");
            System.out.println("27088 -   Actual Contribution: $" + String.format("%.2f", getRssbContribution()));
        }

        System.out.println("27088 - Thank you for your service!");
        System.out.println("=".repeat(70));
    }
}