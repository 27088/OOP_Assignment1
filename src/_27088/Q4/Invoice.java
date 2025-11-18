package _27088.Q4;

import java.time.LocalDate;

/**
 * Invoice information with amount validation
 * Student ID: 27088
 */
class Invoice extends Inspection {
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(int id, LocalDate createdDate, LocalDate updatedDate,
                   String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity,
                   String poNumber, LocalDate orderDate, double totalAmount,
                   LocalDate deliveryDate, String deliveredBy,
                   String inspectorName, String status, String remarks,
                   String invoiceNo, double invoiceAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy, inspectorName, status, remarks);
        setInvoiceNo(invoiceNo);
        setInvoiceAmount(invoiceAmount);
    }

    public String getInvoiceNo() { return invoiceNo; }

    public void setInvoiceNo(String invoiceNo) {
        if (invoiceNo == null || invoiceNo.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Invoice number cannot be empty");
        }
        this.invoiceNo = invoiceNo;
    }

    public double getInvoiceAmount() { return invoiceAmount; }

    public void setInvoiceAmount(double invoiceAmount) {
        if (invoiceAmount <= 0) {
            throw new IllegalArgumentException("27088: Invoice amount must be greater than 0");
        }
        this.invoiceAmount = invoiceAmount;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Invoice No: " + invoiceNo);
        System.out.println("27088 - Invoice Amount: $" + invoiceAmount);
        System.out.println("27088 ------------------------");
    }
}