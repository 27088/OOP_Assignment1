package _27088.Q4;

import java.time.LocalDate;

/**
 * Purchase Order with total amount validation
 * Student ID: 27088
 */
class PurchaseOrder extends Product {
    private String poNumber;
    private LocalDate orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, LocalDate createdDate, LocalDate updatedDate,
                         String orgName, String address, String contactEmail,
                         String deptName, String deptCode,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, LocalDate orderDate, double totalAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity);
        setPoNumber(poNumber);
        setOrderDate(orderDate);
        setTotalAmount(totalAmount);
    }

    public String getPoNumber() { return poNumber; }

    public void setPoNumber(String poNumber) {
        if (poNumber == null || poNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: PO number cannot be empty");
        }
        this.poNumber = poNumber;
    }

    public LocalDate getOrderDate() { return orderDate; }

    public void setOrderDate(LocalDate orderDate) {
        if (orderDate == null) {
            throw new IllegalArgumentException("27088: Order date cannot be null");
        }
        this.orderDate = orderDate;
    }

    public double getTotalAmount() { return totalAmount; }

    public void setTotalAmount(double totalAmount) {
        if (totalAmount <= 0) {
            throw new IllegalArgumentException("27088: Total amount must be greater than 0");
        }
        this.totalAmount = totalAmount;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - PO Number: " + poNumber);
        System.out.println("27088 - Order Date: " + orderDate);
        System.out.println("27088 - Total Amount: $" + totalAmount);
        System.out.println("27088 ------------------------");
    }
}