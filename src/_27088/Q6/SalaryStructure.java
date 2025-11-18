package _27088.Q6;

import java.time.LocalDate;

/**
 * Salary structure with allowance validation
 * Student ID: 27088
 */
class SalaryStructure extends PayrollPeriod {
    private double basicPay;
    private double transportAllowance;
    private double housingAllowance;

    public SalaryStructure(int id, LocalDate createdDate, LocalDate updatedDate,
                           String orgName, String orgCode, String rssbNumber, String contactEmail,
                           String deptName, String deptCode, String managerName,
                           String employeeID, String fullName, String position,
                           double baseSalary, boolean rssbRegistered,
                           int month, int year, LocalDate startDate, LocalDate endDate,
                           double basicPay, double transportAllowance, double housingAllowance) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate);
        setBasicPay(basicPay);
        setTransportAllowance(transportAllowance);
        setHousingAllowance(housingAllowance);
    }

    public double getBasicPay() { return basicPay; }

    public void setBasicPay(double basicPay) {
        if (basicPay < 0) {
            throw new IllegalArgumentException("27088: Basic pay cannot be negative");
        }
        this.basicPay = basicPay;
    }

    public double getTransportAllowance() { return transportAllowance; }

    public void setTransportAllowance(double transportAllowance) {
        if (transportAllowance < 0) {
            throw new IllegalArgumentException("27088: Transport allowance cannot be negative");
        }
        this.transportAllowance = transportAllowance;
    }

    public double getHousingAllowance() { return housingAllowance; }

    public void setHousingAllowance(double housingAllowance) {
        if (housingAllowance < 0) {
            throw new IllegalArgumentException("27088: Housing allowance cannot be negative");
        }
        this.housingAllowance = housingAllowance;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Basic Pay: $" + basicPay);
        System.out.println("27088 - Transport Allowance: $" + transportAllowance);
        System.out.println("27088 - Housing Allowance: $" + housingAllowance);
        System.out.println("27088 ------------------------");
    }
}