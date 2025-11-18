package _27088.Q1;

import java.time.LocalDate;

/**
 * Supplier information
 * Student ID: 27088
 */
class Supplier extends Category {
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone;

    public Supplier(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode);
        setSupplierName(supplierName);
        setSupplierEmail(supplierEmail);
        setSupplierPhone(supplierPhone);
    }

    public String getSupplierName() { return supplierName; }

    public void setSupplierName(String supplierName) {
        if (supplierName == null || supplierName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Supplier name cannot be empty");
        }
        this.supplierName = supplierName;
    }

    public String getSupplierEmail() { return supplierEmail; }

    public void setSupplierEmail(String supplierEmail) {
        if (supplierEmail == null || !supplierEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("27088: Invalid email format");
        }
        this.supplierEmail = supplierEmail;
    }

    public String getSupplierPhone() { return supplierPhone; }

    public void setSupplierPhone(String supplierPhone) {
        if (supplierPhone == null || !supplierPhone.matches("\\d{10}")) {
            throw new IllegalArgumentException("27088: Supplier phone must be exactly 10 digits");
        }
        this.supplierPhone = supplierPhone;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Supplier: " + supplierName);
        System.out.println("27088 - Supplier Email: " + supplierEmail);
        System.out.println("27088 - Supplier Phone: " + supplierPhone);
        System.out.println("27088 ------------------------");
    }
}