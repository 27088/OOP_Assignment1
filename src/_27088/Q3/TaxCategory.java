package _27088.Q3;

import java.time.LocalDate;

/**
 * Tax category with rate and code validation
 * Student ID: 27088
 */
class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, LocalDate createdDate, LocalDate updatedDate,
                       String authorityName, String region, String email,
                       String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate, authorityName, region, email);
        setCategoryName(categoryName);
        setRate(rate);
        setCode(code);
    }

    public String getCategoryName() { return categoryName; }

    public void setCategoryName(String categoryName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Category name cannot be empty");
        }
        this.categoryName = categoryName;
    }

    public double getRate() { return rate; }

    public void setRate(double rate) {
        if (rate <= 0) {
            throw new IllegalArgumentException("27088: Tax rate must be greater than 0");
        }
        this.rate = rate;
    }

    public String getCode() { return code; }

    public void setCode(String code) {
        if (code == null || code.length() < 3) {
            throw new IllegalArgumentException("27088: Code must be at least 3 characters");
        }
        this.code = code;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Category: " + categoryName);
        System.out.println("27088 - Tax Rate: " + rate + "%");
        System.out.println("27088 - Code: " + code);
        System.out.println("27088 ------------------------");
    }
}