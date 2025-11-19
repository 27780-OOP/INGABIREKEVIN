package _27780.q1;

import java.util.Date;

public class Inventory extends Sale {
    private final int totalItems;
    private final double stockValue;

    public Inventory(int id, Date createdDate, Date updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel,
                     Date purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                     Date saleDate, int soldQuantity, String customerName,
                     int totalItems, double stockValue) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName,
                saleDate, soldQuantity, customerName);
        if (totalItems < 0 || stockValue < 0) {
            throw new IllegalArgumentException("Inventory totals must be non-negative");
        }
        this.totalItems = totalItems;
        this.stockValue = stockValue;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public double getStockValue() {
        return stockValue;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Inventory{" +
                "totalItems=" + totalItems +
                ", stockValue=" + stockValue +
                '}';
    }
}

