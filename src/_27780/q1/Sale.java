package _27780.q1;

import java.util.Date;

public class Sale extends Purchase {
    private final Date saleDate;
    private final int soldQuantity;
    private final String customerName;

    public Sale(int id, Date createdDate, Date updatedDate,
                String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                Date purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                Date saleDate, int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName);
        if (saleDate == null) {
            throw new IllegalArgumentException("Sale date must not be null");
        }
        if (soldQuantity <= 0) {
            throw new IllegalArgumentException("Sold quantity must be greater than 0");
        }
        if (isBlank(customerName)) {
            throw new IllegalArgumentException("Customer name must not be empty");
        }
        this.saleDate = new Date(saleDate.getTime());
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public Date getSaleDate() {
        return new Date(saleDate.getTime());
    }

    public int getSoldQuantity() {
        return soldQuantity;
    }

    public String getCustomerName() {
        return customerName;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Sale{" +
                "saleDate=" + saleDate +
                ", soldQuantity=" + soldQuantity +
                ", customerName='" + customerName + '\'' +
                '}';
    }
}

