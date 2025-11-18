package _27088.Q3;

import java.time.LocalDate;

/**
 * Tax Authority information with validation
 * Student ID: 27088
 */
class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, LocalDate createdDate, LocalDate updatedDate,
                        String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        setAuthorityName(authorityName);
        setRegion(region);
        setEmail(email);
    }

    public String getAuthorityName() { return authorityName; }

    public void setAuthorityName(String authorityName) {
        if (authorityName == null || authorityName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Authority name cannot be empty");
        }
        this.authorityName = authorityName;
    }

    public String getRegion() { return region; }

    public void setRegion(String region) {
        if (region == null || region.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Region cannot be empty");
        }
        this.region = region;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("27088: Invalid email format");
        }
        this.email = email;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Authority: " + authorityName);
        System.out.println("27088 - Region: " + region);
        System.out.println("27088 - Email: " + email);
        System.out.println("27088 ------------------------");
    }
}