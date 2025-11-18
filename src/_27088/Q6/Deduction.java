package _27088.Q6;

import java.time.LocalDate;

/**
 * Deductions with RSSB contribution calculation
 * Student ID: 27088
 */
class Deduction extends SalaryStructure {
    private double rssbContribution;
    private double payeTax;
    private double loanDeduction;

    public Deduction(int id, LocalDate createdDate, LocalDate updatedDate,
                     String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     String employeeID, String fullName, String position,
                     double baseSalary, boolean rssbRegistered,
                     int month, int year, LocalDate startDate, LocalDate endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double rssbContribution, double payeTax, double loanDeduction) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance);
        setRssbContribution(rssbContribution);
        setPayeTax(payeTax);
        setLoanDeduction(loanDeduction);
    }

    public double getRssbContribution() { return rssbContribution; }

    public void setRssbContribution(double rssbContribution) {
        if (rssbContribution < 0) {
            throw new IllegalArgumentException("27088: RSSB contribution cannot be negative");
        }
        // Auto-calculate RSSB if not provided (5% of basic pay)
        if (rssbContribution == 0 && isRssbRegistered()) {
            this.rssbContribution = getBasicPay() * 0.05;
        } else {
            this.rssbContribution = rssbContribution;
        }
    }

    public double getPayeTax() { return payeTax; }

    public void setPayeTax(double payeTax) {
        if (payeTax < 0) {
            throw new IllegalArgumentException("27088: PAYE tax cannot be negative");
        }
        this.payeTax = payeTax;
    }

    public double getLoanDeduction() { return loanDeduction; }

    public void setLoanDeduction(double loanDeduction) {
        if (loanDeduction < 0) {
            throw new IllegalArgumentException("27088: Loan deduction cannot be negative");
        }
        this.loanDeduction = loanDeduction;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - RSSB Contribution: $" + rssbContribution);
        System.out.println("27088 - PAYE Tax: $" + payeTax);
        System.out.println("27088 - Loan Deduction: $" + loanDeduction);
        System.out.println("27088 ------------------------");
    }
}