package _27088.Q1;

import java.time.LocalDate;

/**
 * Sales transaction record
 * Student ID: 27088
 */
class Sale extends Purchase {
    private LocalDate saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, LocalDate createdDate, LocalDate updatedDate,
                String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                LocalDate purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                LocalDate saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName);
        setSaleDate(saleDate);
        setSoldQuantity(soldQuantity);
        setCustomerName(customerName);
    }

    public LocalDate getSaleDate() { return saleDate; }

    public void setSaleDate(LocalDate saleDate) {
        if (saleDate == null) {
            throw new IllegalArgumentException("27088: Sale date cannot be null");
        }
        this.saleDate = saleDate;
    }

    public int getSoldQuantity() { return soldQuantity; }

    public void setSoldQuantity(int soldQuantity) {
        if (soldQuantity <= 0) {
            throw new IllegalArgumentException("27088: Sold quantity must be greater than 0");
        }
        this.soldQuantity = soldQuantity;
    }

    public String getCustomerName() { return customerName; }

    public void setCustomerName(String customerName) {
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Customer name cannot be empty");
        }
        this.customerName = customerName;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Sale Date: " + saleDate);
        System.out.println("27088 - Sold Quantity: " + soldQuantity);
        System.out.println("27088 - Customer: " + customerName);
        System.out.println("27088 ------------------------");
    }
}