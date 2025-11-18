package _27088.Q3;

import java.time.LocalDate;

/**
 * Final Tax Record class with tax computation
 * Student ID: 27088
 */
final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     LocalDate assessmentDate, double assessedTax,
                     LocalDate paymentDate, double paymentAmount,
                     String receiptNo, double totalTax) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax,
                paymentDate, paymentAmount);
        setReceiptNo(receiptNo);
        setTotalTax(totalTax);
    }

    public String getReceiptNo() { return receiptNo; }

    public void setReceiptNo(String receiptNo) {
        if (receiptNo == null || receiptNo.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Receipt number cannot be empty");
        }
        this.receiptNo = receiptNo;
    }

    public double getTotalTax() { return totalTax; }

    public void setTotalTax(double totalTax) {
        if (totalTax < 0) {
            throw new IllegalArgumentException("27088: Total tax cannot be negative");
        }
        this.totalTax = totalTax;
    }

    /**
     * Computes payable tax using formula: (salary × rate) - credits
     * @return calculated tax amount
     */
    public double computeTax() {
        double salary = getSalary();
        double rate = getRate() / 100; // Convert percentage to decimal
        double taxCredits = calculateTaxCredits();

        double grossTax = salary * rate;
        double payableTax = grossTax - taxCredits;

        // Ensure tax is not negative
        payableTax = Math.max(0, payableTax);

        System.out.println("27088 - TAX COMPUTATION:");
        System.out.println("27088 - Annual Salary: $" + salary);
        System.out.println("27088 - Tax Rate: " + getRate() + "%");
        System.out.println("27088 - Gross Tax: $" + grossTax);
        System.out.println("27088 - Tax Credits: $" + taxCredits);
        System.out.println("27088 - Payable Tax: $" + payableTax);

        return payableTax;
    }

    /**
     * Calculates tax credits based on various factors
     * @return total tax credits
     */
    private double calculateTaxCredits() {
        double credits = 0;

        // Basic personal allowance
        credits += 1000;

        // Additional credits based on income level
        double salary = getSalary();
        if (salary < 20000) {
            credits += 500; // Low income additional credit
        } else if (salary > 50000) {
            credits += 200; // High income reduced credit
        }

        return credits;
    }

    public void generateTaxStatement() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("27088 - TAX ADMINISTRATION SYSTEM - STUDENT ID: 27088");
        System.out.println("=".repeat(70));

        super.displayInfo();

        System.out.println("27088 - Receipt Number: " + receiptNo);
        System.out.println("27088 - Total Tax: $" + totalTax);

        double computedTax = computeTax();

        System.out.println("27088 - Tax Status: " + (computedTax <= getPaymentAmount() ? "PAID" : "PENDING"));
        System.out.println("27088 - Thank you for your tax compliance!");
        System.out.println("=".repeat(70));
    }
}