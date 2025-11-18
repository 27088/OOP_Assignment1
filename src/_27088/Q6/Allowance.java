package _27088.Q6;

import java.time.LocalDate;

/**
 * Allowances with overtime and bonus validation
 * Student ID: 27088
 */
class Allowance extends Deduction {
    private double overtimeHours;
    private double overtimeRate;
    private double bonus;

    public Allowance(int id, LocalDate createdDate, LocalDate updatedDate,
                     String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String deptName, String deptCode, String managerName,
                     String employeeID, String fullName, String position,
                     double baseSalary, boolean rssbRegistered,
                     int month, int year, LocalDate startDate, LocalDate endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double rssbContribution, double payeTax, double loanDeduction,
                     double overtimeHours, double overtimeRate, double bonus) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction);
        setOvertimeHours(overtimeHours);
        setOvertimeRate(overtimeRate);
        setBonus(bonus);
    }

    public double getOvertimeHours() { return overtimeHours; }

    public void setOvertimeHours(double overtimeHours) {
        if (overtimeHours < 0) {
            throw new IllegalArgumentException("27088: Overtime hours cannot be negative");
        }
        this.overtimeHours = overtimeHours;
    }

    public double getOvertimeRate() { return overtimeRate; }

    public void setOvertimeRate(double overtimeRate) {
        if (overtimeRate < 0) {
            throw new IllegalArgumentException("27088: Overtime rate cannot be negative");
        }
        this.overtimeRate = overtimeRate;
    }

    public double getBonus() { return bonus; }

    public void setBonus(double bonus) {
        if (bonus < 0) {
            throw new IllegalArgumentException("27088: Bonus cannot be negative");
        }
        this.bonus = bonus;
    }

    public double calculateOvertimePay() {
        return overtimeHours * overtimeRate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Overtime Hours: " + overtimeHours);
        System.out.println("27088 - Overtime Rate: $" + overtimeRate);
        System.out.println("27088 - Overtime Pay: $" + calculateOvertimePay());
        System.out.println("27088 - Bonus: $" + bonus);
        System.out.println("27088 ------------------------");
    }
}