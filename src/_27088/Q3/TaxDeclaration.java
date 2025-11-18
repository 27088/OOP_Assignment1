package _27088.Q3;

import java.time.LocalDate;

/**
 * Tax declaration with income validation
 * Student ID: 27088
 */
class TaxDeclaration extends Employee {
    private String declarationMonth;
    private double totalIncome;

    public TaxDeclaration(int id, LocalDate createdDate, LocalDate updatedDate,
                          String authorityName, String region, String email,
                          String categoryName, double rate, String code,
                          String tin, String taxpayerName, String address,
                          String employerName, String employerTIN, String contact,
                          String employeeName, double salary, String employeeTIN,
                          String declarationMonth, double totalIncome) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN);
        setDeclarationMonth(declarationMonth);
        setTotalIncome(totalIncome);
    }

    public String getDeclarationMonth() { return declarationMonth; }

    public void setDeclarationMonth(String declarationMonth) {
        if (declarationMonth == null || declarationMonth.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Declaration month cannot be empty");
        }
        this.declarationMonth = declarationMonth;
    }

    public double getTotalIncome() { return totalIncome; }

    public void setTotalIncome(double totalIncome) {
        if (totalIncome < 0) {
            throw new IllegalArgumentException("27088: Total income cannot be negative");
        }
        this.totalIncome = totalIncome;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Declaration Month: " + declarationMonth);
        System.out.println("27088 - Total Income: $" + totalIncome);
        System.out.println("27088 ------------------------");
    }
}