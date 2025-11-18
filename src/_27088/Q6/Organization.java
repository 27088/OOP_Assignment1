package _27088.Q6;

import java.time.LocalDate;

/**
 * Organization information with RSSB validation
 * Student ID: 27088
 */
class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, LocalDate createdDate, LocalDate updatedDate,
                        String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        setOrgName(orgName);
        setOrgCode(orgCode);
        setRssbNumber(rssbNumber);
        setContactEmail(contactEmail);
    }

    public String getOrgName() { return orgName; }

    public void setOrgName(String orgName) {
        if (orgName == null || orgName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Organization name cannot be empty");
        }
        this.orgName = orgName;
    }

    public String getOrgCode() { return orgCode; }

    public void setOrgCode(String orgCode) {
        if (orgCode == null || orgCode.length() < 3) {
            throw new IllegalArgumentException("27088: Organization code must be at least 3 characters");
        }
        this.orgCode = orgCode;
    }

    public String getRssbNumber() { return rssbNumber; }

    public void setRssbNumber(String rssbNumber) {
        if (rssbNumber == null || !rssbNumber.matches("\\d{8}")) {
            throw new IllegalArgumentException("27088: RSSB number must be exactly 8 digits");
        }
        this.rssbNumber = rssbNumber;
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
        System.out.println("27088 - Org Code: " + orgCode);
        System.out.println("27088 - RSSB Number: " + rssbNumber);
        System.out.println("27088 - Contact Email: " + contactEmail);
        System.out.println("27088 ------------------------");
    }
}