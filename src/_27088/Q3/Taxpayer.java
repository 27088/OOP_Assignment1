package _27088.Q3;

import java.time.LocalDate;

/**
 * Taxpayer information with TIN validation
 * Student ID: 27088
 */
class Taxpayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    private String address;

    public Taxpayer(int id, LocalDate createdDate, LocalDate updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code);
        setTin(tin);
        setTaxpayerName(taxpayerName);
        setAddress(address);
    }

    public String getTin() { return tin; }

    public void setTin(String tin) {
        if (tin == null || !tin.matches("\\d{9}")) {
            throw new IllegalArgumentException("27088: TIN must be exactly 9 digits");
        }
        this.tin = tin;
    }

    public String getTaxpayerName() { return taxpayerName; }

    public void setTaxpayerName(String taxpayerName) {
        if (taxpayerName == null || taxpayerName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Taxpayer name cannot be empty");
        }
        this.taxpayerName = taxpayerName;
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
        System.out.println("27088 - TIN: " + tin);
        System.out.println("27088 - Taxpayer: " + taxpayerName);
        System.out.println("27088 - Address: " + address);
        System.out.println("27088 ------------------------");
    }
}