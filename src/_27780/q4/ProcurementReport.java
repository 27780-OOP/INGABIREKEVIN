package _27780.q4;

import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;

public final class ProcurementReport extends Invoice {
    private final Date reportDate;
    private final String summary;
    private final DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public ProcurementReport(int id, Date createdDate, Date updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, Date orderDate, double totalAmount,
                             Date deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             Date reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode,
                supplierName, supplierTIN, contact,
                productName, unitPrice, quantity,
                poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy,
                inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        if (reportDate == null) {
            throw new IllegalArgumentException("Report date must not be null");
        }
        if (summary == null) {
            throw new IllegalArgumentException("Summary must not be null");
        }
        this.reportDate = new Date(reportDate.getTime());
        this.summary = summary;
    }

    public Date getReportDate() {
        return new Date(reportDate.getTime());
    }

    public String getSummary() {
        return summary;
    }

    public double calculateTotal(List<Invoice> invoices) {
        if (invoices == null) {
            throw new IllegalArgumentException("Invoices list must not be null");
        }
        return invoices.stream().mapToDouble(Invoice::getInvoiceAmount).sum();
    }

    public String formattedTotal(List<Invoice> invoices) {
        return decimalFormat.format(calculateTotal(invoices));
    }

    @Override
    public String toString() {
        return super.toString() +
                ", ProcurementReport{" +
                "reportDate=" + reportDate +
                ", summary='" + summary + '\'' +
                '}';
    }
}

