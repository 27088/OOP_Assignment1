package _27088.Q5;

import java.time.LocalDate;

/**
 * Institution information with code validation
 * Student ID: 27088
 */
class Institution extends Entity {
    private String institutionName;
    private String code;
    private String address;

    public Institution(int id, LocalDate createdDate, LocalDate updatedDate,
                       String institutionName, String code, String address) {
        super(id, createdDate, updatedDate);
        setInstitutionName(institutionName);
        setCode(code);
        setAddress(address);
    }

    public String getInstitutionName() { return institutionName; }

    public void setInstitutionName(String institutionName) {
        if (institutionName == null || institutionName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Institution name cannot be empty");
        }
        this.institutionName = institutionName;
    }

    public String getCode() { return code; }

    public void setCode(String code) {
        if (code == null || code.length() < 3) {
            throw new IllegalArgumentException("27088: Code must be at least 3 characters");
        }
        this.code = code;
    }

    public String getAddress() { return address; }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Address cannot be empty");
        }
        this.address = address;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Institution: " + institutionName);
        System.out.println("27088 - Code: " + code);
        System.out.println("27088 - Address: " + address);
        System.out.println("27088 ------------------------");
    }
}