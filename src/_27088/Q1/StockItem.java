package _27088.Q1;

import java.time.LocalDate;

/**
 * Stock item with quantity information
 * Student ID: 27088
 */
class StockItem extends Product {
    private int quantityAvailable;
    private int reorderLevel;

    public StockItem(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit);
        setQuantityAvailable(quantityAvailable);
        setReorderLevel(reorderLevel);
    }

    public int getQuantityAvailable() { return quantityAvailable; }

    public void setQuantityAvailable(int quantityAvailable) {
        if (quantityAvailable < 0) {
            throw new IllegalArgumentException("27088: Quantity cannot be negative");
        }
        this.quantityAvailable = quantityAvailable;
    }

    public int getReorderLevel() { return reorderLevel; }

    public void setReorderLevel(int reorderLevel) {
        if (reorderLevel < 0) {
            throw new IllegalArgumentException("27088: Reorder level cannot be negative");
        }
        this.reorderLevel = reorderLevel;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Quantity Available: " + quantityAvailable);
        System.out.println("27088 - Reorder Level: " + reorderLevel);
        System.out.println("27088 ------------------------");
    }
}