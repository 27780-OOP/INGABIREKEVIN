package _27780.q4;

import java.util.Date;

public class Delivery extends PurchaseOrder {
    private final Date deliveryDate;
    private final String deliveredBy;

    public Delivery(int id, Date createdDate, Date updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact,
                    String productName, double unitPrice, int quantity,
                    String poNumber, Date orderDate, double totalAmount,
                    Date deliveryDate, String deliveredBy) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount);
        if (deliveryDate == null) {
            throw new IllegalArgumentException("Delivery date must not be null");
        }
        if (isBlank(deliveredBy)) {
            throw new IllegalArgumentException("Delivered by must not be empty");
        }
        this.deliveryDate = new Date(deliveryDate.getTime());
        this.deliveredBy = deliveredBy;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public Date getDeliveryDate() {
        return new Date(deliveryDate.getTime());
    }

    public String getDeliveredBy() {
        return deliveredBy;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Delivery{" +
                "deliveryDate=" + deliveryDate +
                ", deliveredBy='" + deliveredBy + '\'' +
                '}';
    }
}

