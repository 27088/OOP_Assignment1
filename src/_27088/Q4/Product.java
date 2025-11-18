package _27088.Q4;

import java.time.LocalDate;

/**
 * Product information with price and quantity validation
 * Student ID: 27088
 */
class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int quantity;

    public Product(int id, LocalDate createdDate, LocalDate updatedDate,
                   String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact);
        setProductName(productName);
        setUnitPrice(unitPrice);
        setQuantity(quantity);
    }

    public String getProductName() { return productName; }

    public void setProductName(String productName) {
        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Product name cannot be empty");
        }
        this.productName = productName;
    }

    public double getUnitPrice() { return unitPrice; }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice <= 0) {
            throw new IllegalArgumentException("27088: Unit price must be greater than 0");
        }
        this.unitPrice = unitPrice;
    }

    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("27088: Quantity cannot be negative");
        }
        this.quantity = quantity;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Product: " + productName);
        System.out.println("27088 - Unit Price: $" + unitPrice);
        System.out.println("27088 - Quantity: " + quantity);
        System.out.println("27088 ------------------------");
    }
}