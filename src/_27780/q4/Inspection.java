package _27780.q4;

import java.util.Date;

public class Inspection extends Delivery {
    private final String inspectorName;
    private final String status;
    private final String remarks;

    public Inspection(int id, Date createdDate, Date updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity,
                      String poNumber, Date orderDate, double totalAmount,
                      Date deliveryDate, String deliveredBy,
                      String inspectorName, String status, String remarks) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy);
        if (isBlank(inspectorName)) {
            throw new IllegalArgumentException("Inspector name must not be empty");
        }
        if (status == null || !(status.equalsIgnoreCase("Passed") || status.equalsIgnoreCase("Failed"))) {
            throw new IllegalArgumentException("Status must be Passed or Failed");
        }
        if (remarks == null) {
            throw new IllegalArgumentException("Remarks must not be null");
        }
        this.inspectorName = inspectorName;
        this.status = status;
        this.remarks = remarks;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getInspectorName() {
        return inspectorName;
    }

    public String getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Inspection{" +
                "inspectorName='" + inspectorName + '\'' +
                ", status='" + status + '\'' +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}

