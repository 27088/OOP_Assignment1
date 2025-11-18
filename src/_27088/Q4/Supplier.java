package _27088.Q4;

import java.time.LocalDate;

/**
 * Supplier information with TIN and contact validation
 * Student ID: 27088
 */
class Supplier extends Department {
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(int id, LocalDate createdDate, LocalDate updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail, deptName, deptCode);
        setSupplierName(supplierName);
        setSupplierTIN(supplierTIN);
        setContact(contact);
    }

    public String getSupplierName() { return supplierName; }

    public void setSupplierName(String supplierName) {
        if (supplierName == null || supplierName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Supplier name cannot be empty");
        }
        this.supplierName = supplierName;
    }

    public String getSupplierTIN() { return supplierTIN; }

    public void setSupplierTIN(String supplierTIN) {
        if (supplierTIN == null || !supplierTIN.matches("\\d{9}")) {
            throw new IllegalArgumentException("27088: Supplier TIN must be exactly 9 digits");
        }
        this.supplierTIN = supplierTIN;
    }

    public String getContact() { return contact; }

    public void setContact(String contact) {
        if (contact == null || !contact.matches("\\d{10}")) {
            throw new IllegalArgumentException("27088: Contact must be exactly 10 digits");
        }
        this.contact = contact;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Supplier: " + supplierName);
        System.out.println("27088 - Supplier TIN: " + supplierTIN);
        System.out.println("27088 - Contact: " + contact);
        System.out.println("27088 ------------------------");
    }
}