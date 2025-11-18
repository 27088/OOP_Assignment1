package _27088.Q1;

import java.time.LocalDate;

/**
 * Final stock report class - cannot be extended
 * Generates comprehensive stock summary
 * Student ID: 27088
 */
final class StockReport extends Inventory {
    private LocalDate reportDate;
    private String remarks;

    public StockReport(int id, LocalDate createdDate, LocalDate updatedDate,
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       LocalDate purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                       LocalDate saleDate, int soldQuantity, String customerName,
                       int totalItems, double stockValue,
                       LocalDate reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName,
                saleDate, soldQuantity, customerName, totalItems, stockValue);
        setReportDate(reportDate);
        setRemarks(remarks);
    }

    public LocalDate getReportDate() { return reportDate; }

    public void setReportDate(LocalDate reportDate) {
        if (reportDate == null) {
            throw new IllegalArgumentException("27088: Report date cannot be null");
        }
        this.reportDate = reportDate;
    }

    public String getRemarks() { return remarks; }

    public void setRemarks(String remarks) {
        if (remarks == null || remarks.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Remarks cannot be empty");
        }
        this.remarks = remarks;
    }

    /**
     * Generates comprehensive stock report with student ID concatenation
     * Summarizes total stock, sales, and inventory status
     */
    public void generateReport() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("27088 - STOCK MANAGEMENT SYSTEM REPORT");
        System.out.println("27088 - Student ID: 27088 - Mushimire Victor");
        System.out.println("=".repeat(70));

        // Display all inherited information
        super.displayInfo();

        // Additional report calculations
        double totalSalesValue = getSoldQuantity() * getUnitPrice();
        double totalPurchaseValue = getPurchasedQuantity() * getUnitPrice();
        int netQuantity = getQuantityAvailable() + getPurchasedQuantity() - getSoldQuantity();

        System.out.println("27088 - REPORT SUMMARY:");
        System.out.println("27088 - Report Date: " + reportDate);
        System.out.println("27088 - Remarks: " + remarks);
        System.out.println("27088 - Total Sales Value: $" + totalSalesValue);
        System.out.println("27088 - Total Purchase Value: $" + totalPurchaseValue);
        System.out.println("27088 - Net Available Quantity: " + netQuantity);

        // Stock status assessment
        if (getQuantityAvailable() <= getReorderLevel()) {
            System.out.println("27088 - ⚠️  STATUS: LOW STOCK - Reorder needed!");
        } else if (getQuantityAvailable() > getStockLimit()) {
            System.out.println("27088 - ⚠️  STATUS: OVERSTOCK - Consider reducing inventory");
        } else {
            System.out.println("27088 - ✅ STATUS: STOCK LEVEL NORMAL");
        }

        System.out.println("27088 - End of Report");
        System.out.println("=".repeat(70));
    }
}