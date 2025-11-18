package _27088.Q1;

import java.time.LocalDate;

/**
 * Product definition with pricing
 * Student ID: 27088
 */
class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int stockLimit;

    public Product(int id, LocalDate createdDate, LocalDate updatedDate,
                   String warehouseName, String location, String contactNumber,
                   String categoryName, String categoryCode,
                   String supplierName, String supplierEmail, String supplierPhone,
                   String productName, double unitPrice, int stockLimit) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone);
        setProductName(productName);
        setUnitPrice(unitPrice);
        setStockLimit(stockLimit);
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

    public int getStockLimit() { return stockLimit; }

    public void setStockLimit(int stockLimit) {
        if (stockLimit < 0) {
            throw new IllegalArgumentException("27088: Stock limit cannot be negative");
        }
        this.stockLimit = stockLimit;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Product: " + productName);
        System.out.println("27088 - Unit Price: $" + unitPrice);
        System.out.println("27088 - Stock Limit: " + stockLimit);
        System.out.println("27088 ------------------------");
    }
}