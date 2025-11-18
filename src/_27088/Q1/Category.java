package _27088.Q1;

import java.time.LocalDate;

/**
 * Product category classification
 * Student ID: 27088
 */
class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        setCategoryName(categoryName);
        setCategoryCode(categoryCode);
    }

    public String getCategoryName() { return categoryName; }

    public void setCategoryName(String categoryName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Category name cannot be empty");
        }
        this.categoryName = categoryName;
    }

    public String getCategoryCode() { return categoryCode; }

    public void setCategoryCode(String categoryCode) {
        if (categoryCode == null || categoryCode.length() < 3 ||
                !categoryCode.matches("[a-zA-Z0-9]+")) {
            throw new IllegalArgumentException("27088: Category code must be alphanumeric and at least 3 characters");
        }
        this.categoryCode = categoryCode;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Category: " + categoryName);
        System.out.println("27088 - Category Code: " + categoryCode);
        System.out.println("27088 ------------------------");
    }
}