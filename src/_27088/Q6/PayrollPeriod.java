package _27088.Q6;

import java.time.LocalDate;

/**
 * Payroll period with date validation
 * Student ID: 27088
 */
class PayrollPeriod extends Employee {
    private int month;
    private int year;
    private LocalDate startDate;
    private LocalDate endDate;

    public PayrollPeriod(int id, LocalDate createdDate, LocalDate updatedDate,
                         String orgName, String orgCode, String rssbNumber, String contactEmail,
                         String deptName, String deptCode, String managerName,
                         String employeeID, String fullName, String position,
                         double baseSalary, boolean rssbRegistered,
                         int month, int year, LocalDate startDate, LocalDate endDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered);
        setMonth(month);
        setYear(year);
        setStartDate(startDate);
        setEndDate(endDate);
    }

    public int getMonth() { return month; }

    public void setMonth(int month) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("27088: Month must be between 1 and 12");
        }
        this.month = month;
    }

    public int getYear() { return year; }

    public void setYear(int year) {
        if (year < 2000) {
            throw new IllegalArgumentException("27088: Year must be 2000 or later");
        }
        this.year = year;
    }

    public LocalDate getStartDate() { return startDate; }

    public void setStartDate(LocalDate startDate) {
        if (startDate == null) {
            throw new IllegalArgumentException("27088: Start date cannot be null");
        }
        this.startDate = startDate;
    }

    public LocalDate getEndDate() { return endDate; }

    public void setEndDate(LocalDate endDate) {
        if (endDate == null) {
            throw new IllegalArgumentException("27088: End date cannot be null");
        }
        this.endDate = endDate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Payroll Period: " + month + "/" + year);
        System.out.println("27088 - Start Date: " + startDate);
        System.out.println("27088 - End Date: " + endDate);
        System.out.println("27088 ------------------------");
    }
}