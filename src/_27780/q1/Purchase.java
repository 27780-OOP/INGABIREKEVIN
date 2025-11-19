package _27780.q1;

import java.util.Date;

public class Purchase extends StockItem {
    private final Date purchaseDate;
    private final int purchasedQuantity;
    private final String purchaseSupplierName;

    public Purchase(int id, Date createdDate, Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    Date purchaseDate, int purchasedQuantity, String purchaseSupplierName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        if (purchaseDate == null) {
            throw new IllegalArgumentException("Purchase date must not be null");
        }
        if (purchasedQuantity <= 0) {
            throw new IllegalArgumentException("Purchased quantity must be greater than 0");
        }
        if (isBlank(purchaseSupplierName)) {
            throw new IllegalArgumentException("Purchase supplier name must not be empty");
        }
        this.purchaseDate = new Date(purchaseDate.getTime());
        this.purchasedQuantity = purchasedQuantity;
        this.purchaseSupplierName = purchaseSupplierName;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public Date getPurchaseDate() {
        return new Date(purchaseDate.getTime());
    }

    public int getPurchasedQuantity() {
        return purchasedQuantity;
    }

    public String getPurchaseSupplierName() {
        return purchaseSupplierName;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Purchase{" +
                "purchaseDate=" + purchaseDate +
                ", purchasedQuantity=" + purchasedQuantity +
                ", purchaseSupplierName='" + purchaseSupplierName + '\'' +
                '}';
    }
}

