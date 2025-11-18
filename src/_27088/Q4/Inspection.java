package _27088.Q4;

import java.time.LocalDate;

/**
 * Inspection information with status validation
 * Student ID: 27088
 */
class Inspection extends Delivery {
    private String inspectorName;
    private String status;
    private String remarks;

    public Inspection(int id, LocalDate createdDate, LocalDate updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, LocalDate orderDate, double totalAmount,
                      LocalDate deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy);
        setInspectorName(inspectorName);
        setStatus(status);
        setRemarks(remarks);
    }

    public String getInspectorName() { return inspectorName; }

    public void setInspectorName(String inspectorName) {
        if (inspectorName == null || inspectorName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Inspector name cannot be empty");
        }
        this.inspectorName = inspectorName;
    }

    public String getStatus() { return status; }

    public void setStatus(String status) {
        if (!status.equals("Passed") && !status.equals("Failed")) {
            throw new IllegalArgumentException("27088: Status must be 'Passed' or 'Failed'");
        }
        this.status = status;
    }

    public String getRemarks() { return remarks; }

    public void setRemarks(String remarks) {
        if (remarks == null || remarks.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Remarks cannot be empty");
        }
        this.remarks = remarks;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Inspector: " + inspectorName);
        System.out.println("27088 - Status: " + status);
        System.out.println("27088 - Remarks: " + remarks);
        System.out.println("27088 ------------------------");
    }
}