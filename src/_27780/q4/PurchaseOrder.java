package _27780.q4;

import java.util.Date;

public class PurchaseOrder extends Product {
    private final String poNumber;
    private final Date orderDate;
    private final double totalAmount;

    public PurchaseOrder(int id, Date createdDate, Date updatedDate,
                         String orgName, String address, String contactEmail,
                         String deptName, String deptCode,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity,
                         String poNumber, Date orderDate, double totalAmount) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity);
        if (isBlank(poNumber)) {
            throw new IllegalArgumentException("PO number must not be empty");
        }
        if (orderDate == null) {
            throw new IllegalArgumentException("Order date must not be null");
        }
        if (totalAmount <= 0) {
            throw new IllegalArgumentException("Total amount must be greater than 0");
        }
        this.poNumber = poNumber;
        this.orderDate = new Date(orderDate.getTime());
        this.totalAmount = totalAmount;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getPoNumber() {
        return poNumber;
    }

    public Date getOrderDate() {
        return new Date(orderDate.getTime());
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", PurchaseOrder{" +
                "poNumber='" + poNumber + '\'' +
                ", orderDate=" + orderDate +
                ", totalAmount=" + totalAmount +
                '}';
    }
}

