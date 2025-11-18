package _27088.Q4;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Final Procurement Report class with total calculation
 * Student ID: 27088
 */
final class ProcurementReport extends Invoice {
    private LocalDate reportDate;
    private String summary;
    private List<Double> invoiceAmounts;

    public ProcurementReport(int id, LocalDate createdDate, LocalDate updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, LocalDate orderDate, double totalAmount,
                             LocalDate deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             LocalDate reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy, inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        setReportDate(reportDate);
        setSummary(summary);
        this.invoiceAmounts = new ArrayList<>();
        this.invoiceAmounts.add(invoiceAmount);
    }

    public LocalDate getReportDate() { return reportDate; }

    public void setReportDate(LocalDate reportDate) {
        if (reportDate == null) {
            throw new IllegalArgumentException("27088: Report date cannot be null");
        }
        this.reportDate = reportDate;
    }

    public String getSummary() { return summary; }

    public void setSummary(String summary) {
        if (summary == null || summary.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Summary cannot be empty");
        }
        this.summary = summary;
    }

    public void addInvoiceAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("27088: Invoice amount must be greater than 0");
        }
        this.invoiceAmounts.add(amount);
    }

    /**
     * Calculates total procurement amount = sum of all invoice amounts
     * @return total calculated amount
     */
    public double calculateTotal() {
        double total = 0;

        System.out.println("27088 - PROCUREMENT TOTAL CALCULATION:");
        System.out.println("27088 - Number of Invoices: " + invoiceAmounts.size());

        for (int i = 0; i < invoiceAmounts.size(); i++) {
            double amount = invoiceAmounts.get(i);
            System.out.println("27088 - Invoice " + (i + 1) + ": $" + amount);
            total += amount;
        }

        System.out.println("27088 - Total Procurement Amount: $" + total);
        return total;
    }

    public void generateReport() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("27088 - PROCUREMENT MANAGEMENT SYSTEM - STUDENT ID: 27088");
        System.out.println("=".repeat(70));

        super.displayInfo();

        System.out.println("27088 - Report Date: " + reportDate);
        System.out.println("27088 - Summary: " + summary);

        double totalProcurement = calculateTotal();

        // Additional analysis
        System.out.println("27088 - PROCUREMENT ANALYSIS:");
        System.out.println("27088 - Inspection Status: " + getStatus());
        System.out.println("27088 - Product Value: $" + (getUnitPrice() * getQuantity()));
        System.out.println("27088 - PO vs Invoice Difference: $" + (getTotalAmount() - getInvoiceAmount()));

        if (getStatus().equals("Passed")) {
            System.out.println("27088 - ✅ PROCUREMENT COMPLETED SUCCESSFULLY");
        } else {
            System.out.println("27088 - ⚠️  PROCUREMENT REQUIRES ATTENTION");
        }

        System.out.println("27088 - Total Procurement Value: $" + totalProcurement);
        System.out.println("=".repeat(70));
    }
}