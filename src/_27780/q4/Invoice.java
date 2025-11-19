package _27780.q4;

import java.util.Date;

public class Invoice extends Inspection {
    private final String invoiceNo;
    private final double invoiceAmount;

    public Invoice(int id, Date createdDate, Date updatedDate,
                   String orgName, String address, String contactEmail,
                   String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity,
                   String poNumber, Date orderDate, double totalAmount,
                   Date deliveryDate, String deliveredBy,
                   String inspectorName, String status, String remarks,
                   String invoiceNo, double invoiceAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks);
        if (isBlank(invoiceNo)) {
            throw new IllegalArgumentException("Invoice number must not be empty");
        }
        if (invoiceAmount <= 0) {
            throw new IllegalArgumentException("Invoice amount must be greater than 0");
        }
        this.invoiceNo = invoiceNo;
        this.invoiceAmount = invoiceAmount;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public double getInvoiceAmount() {
        return invoiceAmount;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Invoice{" +
                "invoiceNo='" + invoiceNo + '\'' +
                ", invoiceAmount=" + invoiceAmount +
                '}';
    }
}

