package _27088.Q3;

import java.time.LocalDate;

/**
 * Tax assessment with tax amount validation
 * Student ID: 27088
 */
class TaxAssessment extends TaxDeclaration {
    private LocalDate assessmentDate;
    private double assessedTax;

    public TaxAssessment(int id, LocalDate createdDate, LocalDate updatedDate,
                         String authorityName, String region, String email,
                         String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address,
                         String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String employeeTIN,
                         String declarationMonth, double totalIncome,
                         LocalDate assessmentDate, double assessedTax) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome);
        setAssessmentDate(assessmentDate);
        setAssessedTax(assessedTax);
    }

    public LocalDate getAssessmentDate() { return assessmentDate; }

    public void setAssessmentDate(LocalDate assessmentDate) {
        if (assessmentDate == null) {
            throw new IllegalArgumentException("27088: Assessment date cannot be null");
        }
        this.assessmentDate = assessmentDate;
    }

    public double getAssessedTax() { return assessedTax; }

    public void setAssessedTax(double assessedTax) {
        if (assessedTax < 0) {
            throw new IllegalArgumentException("27088: Assessed tax cannot be negative");
        }
        this.assessedTax = assessedTax;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Assessment Date: " + assessmentDate);
        System.out.println("27088 - Assessed Tax: $" + assessedTax);
        System.out.println("27088 ------------------------");
    }
}