package _27780.q1;

import java.util.Date;

public class Product extends Supplier {
    private final String productName;
    private final double unitPrice;
    private final int stockLimit;

    public Product(int id, Date createdDate, Date updatedDate,
                   String warehouseName, String location, String contactNumber,
                   String categoryName, String categoryCode,
                   String supplierName, String supplierEmail, String supplierPhone,
                   String productName, double unitPrice, int stockLimit) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone);
        if (isBlank(productName)) {
            throw new IllegalArgumentException("Product name must not be empty");
        }
        if (unitPrice <= 0) {
            throw new IllegalArgumentException("Unit price must be greater than 0");
        }
        if (stockLimit < 0) {
            throw new IllegalArgumentException("Stock limit must be non-negative");
        }
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.stockLimit = stockLimit;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getStockLimit() {
        return stockLimit;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Product{" +
                "productName='" + productName + '\'' +
                ", unitPrice=" + unitPrice +
                ", stockLimit=" + stockLimit +
                '}';
    }
}

