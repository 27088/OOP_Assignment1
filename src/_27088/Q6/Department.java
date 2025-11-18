package _27088.Q6;

import java.time.LocalDate;

/**
 * Department information with validation
 * Student ID: 27088
 */
class Department extends Organization {
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate,
                      String orgName, String orgCode, String rssbNumber, String contactEmail,
                      String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);
        setDeptName(deptName);
        setDeptCode(deptCode);
        setManagerName(managerName);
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
        if (deptCode == null || deptCode.length() < 3) {
            throw new IllegalArgumentException("27088: Department code must be at least 3 characters");
        }
        this.deptCode = deptCode;
    }

    public String getManagerName() { return managerName; }

    public void setManagerName(String managerName) {
        if (managerName == null || managerName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Manager name cannot be empty");
        }
        this.managerName = managerName;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Department: " + deptName);
        System.out.println("27088 - Dept Code: " + deptCode);
        System.out.println("27088 - Manager: " + managerName);
        System.out.println("27088 ------------------------");
    }
}