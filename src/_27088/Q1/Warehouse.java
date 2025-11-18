package _27088.Q1;

import java.time.LocalDate;

/**
 * Warehouse entity extending base Entity
 * Represents physical storage locations
 * Student ID: 27088
 */
class Warehouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber;

    public Warehouse(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        setWarehouseName(warehouseName);
        setLocation(location);
        setContactNumber(contactNumber);
    }

    public String getWarehouseName() { return warehouseName; }

    public void setWarehouseName(String warehouseName) {
        if (warehouseName == null || warehouseName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Warehouse name cannot be empty");
        }
        this.warehouseName = warehouseName;
    }

    public String getLocation() { return location; }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Location cannot be empty");
        }
        this.location = location;
    }

    public String getContactNumber() { return contactNumber; }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || !contactNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("27088: Contact number must be exactly 10 digits");
        }
        this.contactNumber = contactNumber;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Warehouse: " + warehouseName);
        System.out.println("27088 - Location: " + location);
        System.out.println("27088 - Contact: " + contactNumber);
        System.out.println("27088 ------------------------");
    }
}