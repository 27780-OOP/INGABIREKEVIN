package _27780.q1;

import java.text.DecimalFormat;
import java.util.Date;

public final class StockReport extends Inventory {
    private final Date reportDate;
    private final String remarks;
    private final DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public StockReport(int id, Date createdDate, Date updatedDate,
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       Date purchaseDate, int purchasedQuantity, String purchaseSupplierName,
                       Date saleDate, int soldQuantity, String customerName,
                       int totalItems, double stockValue,
                       Date reportDate, String remarks) {
        super(id, createdDate, updatedDate,
                warehouseName, location, contactNumber,
                categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, purchaseSupplierName,
                saleDate, soldQuantity, customerName,
                totalItems, stockValue);
        if (reportDate == null) {
            throw new IllegalArgumentException("Report date must not be null");
        }
        if (remarks == null) {
            throw new IllegalArgumentException("Remarks must not be null");
        }
        this.reportDate = new Date(reportDate.getTime());
        this.remarks = remarks;
    }

    public Date getReportDate() {
        return new Date(reportDate.getTime());
    }

    public String getRemarks() {
        return remarks;
    }

    public String generateReport() {
        return "Stock Report Date: " + reportDate +
                ", Total Items: " + getTotalItems() +
                ", Stock Value: " + decimalFormat.format(getStockValue()) +
                ", Items Sold: " + getSoldQuantity() +
                ", Remarks: " + remarks;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", StockReport{" +
                "reportDate=" + reportDate +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}

