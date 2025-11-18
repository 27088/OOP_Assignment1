package _27088.Q4;

import java.time.LocalDate;

/**
 * Delivery information with validation
 * Student ID: 27088
 */
class Delivery extends PurchaseOrder {
    private LocalDate deliveryDate;
    private String deliveredBy;

    public Delivery(int id, LocalDate createdDate, LocalDate updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact,
                    String productName, double unitPrice, int quantity,
                    String poNumber, LocalDate orderDate, double totalAmount,
                    LocalDate deliveryDate, String deliveredBy) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount);
        setDeliveryDate(deliveryDate);
        setDeliveredBy(deliveredBy);
    }

    public LocalDate getDeliveryDate() { return deliveryDate; }

    public void setDeliveryDate(LocalDate deliveryDate) {
        if (deliveryDate == null) {
            throw new IllegalArgumentException("27088: Delivery date cannot be null");
        }
        this.deliveryDate = deliveryDate;
    }

    public String getDeliveredBy() { return deliveredBy; }

    public void setDeliveredBy(String deliveredBy) {
        if (deliveredBy == null || deliveredBy.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Delivered by cannot be empty");
        }
        this.deliveredBy = deliveredBy;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Delivery Date: " + deliveryDate);
        System.out.println("27088 - Delivered By: " + deliveredBy);
        System.out.println("27088 ------------------------");
    }
}