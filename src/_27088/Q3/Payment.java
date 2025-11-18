package _27088.Q3;

import java.time.LocalDate;

/**
 * Payment information with amount validation
 * Student ID: 27088
 */
class Payment extends TaxAssessment {
    private LocalDate paymentDate;
    private double paymentAmount;

    public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                   String authorityName, String region, String email,
                   String categoryName, double rate, String code,
                   String tin, String taxpayerName, String address,
                   String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String employeeTIN,
                   String declarationMonth, double totalIncome,
                   LocalDate assessmentDate, double assessedTax,
                   LocalDate paymentDate, double paymentAmount) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax);
        setPaymentDate(paymentDate);
        setPaymentAmount(paymentAmount);
    }

    public LocalDate getPaymentDate() { return paymentDate; }

    public void setPaymentDate(LocalDate paymentDate) {
        if (paymentDate == null) {
            throw new IllegalArgumentException("27088: Payment date cannot be null");
        }
        this.paymentDate = paymentDate;
    }

    public double getPaymentAmount() { return paymentAmount; }

    public void setPaymentAmount(double paymentAmount) {
        if (paymentAmount <= 0) {
            throw new IllegalArgumentException("27088: Payment amount must be greater than 0");
        }
        this.paymentAmount = paymentAmount;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Payment Date: " + paymentDate);
        System.out.println("27088 - Payment Amount: $" + paymentAmount);
        System.out.println("27088 ------------------------");
    }
}