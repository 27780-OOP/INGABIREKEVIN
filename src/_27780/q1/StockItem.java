package _27780.q1;

import java.util.Date;

public class StockItem extends Product {
    private final int quantityAvailable;
    private final int reorderLevel;

    public StockItem(int id, Date createdDate, Date updatedDate,
                     String warehouseName, String location, String contactNumber,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit);
        if (quantityAvailable < 0 || reorderLevel < 0) {
            throw new IllegalArgumentException("Quantity and reorder level must be non-negative");
        }
        this.quantityAvailable = quantityAvailable;
        this.reorderLevel = reorderLevel;
    }

    public int getQuantityAvailable() {
        return quantityAvailable;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", StockItem{" +
                "quantityAvailable=" + quantityAvailable +
                ", reorderLevel=" + reorderLevel +
                '}';
    }
}

