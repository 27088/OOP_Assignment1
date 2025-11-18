package _27088.Q1;

import java.time.LocalDate;

/**
 * Purchase transaction record
 * Student ID: 27088
 */
class Purchase extends StockItem {
    private LocalDate purchaseDate;
    private int purchasedQuantity;
    private String purchaseSupplierName;

    public Purchase(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    LocalDate purchaseDate, int purchasedQuantity, String purchaseSupplierName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        setPurchaseDate(purchaseDate);
        setPurchasedQuantity(purchasedQuantity);
        setPurchaseSupplierName(purchaseSupplierName);
    }

    public LocalDate getPurchaseDate() { return purchaseDate; }

    public void setPurchaseDate(LocalDate purchaseDate) {
        if (purchaseDate == null) {
            throw new IllegalArgumentException("27088: Purchase date cannot be null");
        }
        this.purchaseDate = purchaseDate;
    }

    public int getPurchasedQuantity() { return purchasedQuantity; }

    public void setPurchasedQuantity(int purchasedQuantity) {
        if (purchasedQuantity <= 0) {
            throw new IllegalArgumentException("27088: Purchased quantity must be greater than 0");
        }
        this.purchasedQuantity = purchasedQuantity;
    }

    public String getPurchaseSupplierName() { return purchaseSupplierName; }

    public void setPurchaseSupplierName(String purchaseSupplierName) {
        if (purchaseSupplierName == null || purchaseSupplierName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Purchase supplier name cannot be empty");
        }
        this.purchaseSupplierName = purchaseSupplierName;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Purchase Date: " + purchaseDate);
        System.out.println("27088 - Purchased Quantity: " + purchasedQuantity);
        System.out.println("27088 - Purchase Supplier: " + purchaseSupplierName);
        System.out.println("27088 ------------------------");
    }
}