package _27088.Q1;

import java.time.LocalDate;

/**
 * Inventory summary
 * Student ID: 27088
 */
class Inventory extends Sale {
    private int totalItems;
    private double stockValue;

    public Inventory(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel,
                     LocalDate purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                     LocalDate saleDate, int soldQuantity, String customerName,
                     int totalItems, double stockValue) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName,
                saleDate, soldQuantity, customerName);
        setTotalItems(totalItems);
        setStockValue(stockValue);
    }

    public int getTotalItems() { return totalItems; }

    public void setTotalItems(int totalItems) {
        if (totalItems < 0) {
            throw new IllegalArgumentException("27088: Total items cannot be negative");
        }
        this.totalItems = totalItems;
    }

    public double getStockValue() { return stockValue; }

    public void setStockValue(double stockValue) {
        if (stockValue < 0) {
            throw new IllegalArgumentException("27088: Stock value cannot be negative");
        }
        this.stockValue = stockValue;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Total Items: " + totalItems);
        System.out.println("27088 - Stock Value: $" + stockValue);
        System.out.println("27088 ------------------------");
    }
}