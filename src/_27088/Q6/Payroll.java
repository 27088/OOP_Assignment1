package _27088.Q6;

import java.time.LocalDate;

/**
 * Payroll calculations with gross and net salary
 * Student ID: 27088
 */
class Payroll extends Allowance {
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public Payroll(int id, LocalDate createdDate, LocalDate updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position,
                   double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);
        setGrossSalary(grossSalary);
        setTotalDeductions(totalDeductions);
        setNetSalary(netSalary);
    }

    public double getGrossSalary() { return grossSalary; }

    public void setGrossSalary(double grossSalary) {
        if (grossSalary < 0) {
            throw new IllegalArgumentException("27088: Gross salary cannot be negative");
        }
        this.grossSalary = grossSalary;
    }

    public double getTotalDeductions() { return totalDeductions; }

    public void setTotalDeductions(double totalDeductions) {
        if (totalDeductions < 0) {
            throw new IllegalArgumentException("27088: Total deductions cannot be negative");
        }
        this.totalDeductions = totalDeductions;
    }

    public double getNetSalary() { return netSalary; }

    public void setNetSalary(double netSalary) {
        if (netSalary < 0) {
            throw new IllegalArgumentException("27088: Net salary cannot be negative");
        }
        this.netSalary = netSalary;
    }

    public double calculateGrossSalary() {
        double basic = getBasicPay();
        double transport = getTransportAllowance();
        double housing = getHousingAllowance();
        double overtime = calculateOvertimePay();
        double bonus = getBonus();

        return basic + transport + housing + overtime + bonus;
    }

    public double calculateTotalDeductions() {
        return getRssbContribution() + getPayeTax() + getLoanDeduction();
    }

    public double calculateNetSalary() {
        return calculateGrossSalary() - calculateTotalDeductions();
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Gross Salary: $" + grossSalary);
        System.out.println("27088 - Total Deductions: $" + totalDeductions);
        System.out.println("27088 - Net Salary: $" + netSalary);
        System.out.println("27088 ------------------------");
    }
}