package _27088.Q4;

import java.time.LocalDate;

/**
 * Department information with code validation
 * Student ID: 27088
 */
class Department extends Organization {
    private String deptName;
    private String deptCode;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        setDeptName(deptName);
        setDeptCode(deptCode);
    }

    public String getDeptName() { return deptName; }

    public void setDeptName(String deptName) {
        if (deptName == null || deptName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Department name cannot be empty");
        }
        this.deptName = deptName;
    }

    public String getDeptCode() { return deptCode; }

    public void setDeptCode(String deptCode) {
        if (deptCode == null || deptCode.length() < 3 || !deptCode.matches("[a-zA-Z0-9]+")) {
            throw new IllegalArgumentException("27088: Department code must be alphanumeric and at least 3 characters");
        }
        this.deptCode = deptCode;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Department: " + deptName);
        System.out.println("27088 - Department Code: " + deptCode);
        System.out.println("27088 ------------------------");
    }
}