package _27088.Q4;

import java.time.LocalDate;

/**
 * Organization information with validation
 * Student ID: 27088
 */
class Organization extends Entity {
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, LocalDate createdDate, LocalDate updatedDate,
                        String orgName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        setOrgName(orgName);
        setAddress(address);
        setContactEmail(contactEmail);
    }

    public String getOrgName() { return orgName; }

    public void setOrgName(String orgName) {
        if (orgName == null || orgName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Organization name cannot be empty");
        }
        this.orgName = orgName;
    }

    public String getAddress() { return address; }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Address cannot be empty");
        }
        this.address = address;
    }

    public String getContactEmail() { return contactEmail; }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("27088: Invalid email format");
        }
        this.contactEmail = contactEmail;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Organization: " + orgName);
        System.out.println("27088 - Address: " + address);
        System.out.println("27088 - Contact Email: " + contactEmail);
        System.out.println("27088 ------------------------");
    }
}