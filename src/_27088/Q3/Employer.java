package _27088.Q3;

import java.time.LocalDate;

/**
 * Employer information with contact validation
 * Student ID: 27088
 */
class Employer extends Taxpayer {
    private String employerName;
    private String employerTIN;
    private String contact;

    public Employer(int id, LocalDate createdDate, LocalDate updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address);
        setEmployerName(employerName);
        setEmployerTIN(employerTIN);
        setContact(contact);
    }

    public String getEmployerName() { return employerName; }

    public void setEmployerName(String employerName) {
        if (employerName == null || employerName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Employer name cannot be empty");
        }
        this.employerName = employerName;
    }

    public String getEmployerTIN() { return employerTIN; }

    public void setEmployerTIN(String employerTIN) {
        if (employerTIN == null || !employerTIN.matches("\\d{9}")) {
            throw new IllegalArgumentException("27088: Employer TIN must be exactly 9 digits");
        }
        this.employerTIN = employerTIN;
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
        System.out.println("27088 - Employer: " + employerName);
        System.out.println("27088 - Employer TIN: " + employerTIN);
        System.out.println("27088 - Contact: " + contact);
        System.out.println("27088 ------------------------");
    }
}