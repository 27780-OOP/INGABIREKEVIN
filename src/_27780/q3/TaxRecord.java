package _27780.q3;

import java.text.DecimalFormat;
import java.util.Date;

public final class TaxRecord extends Payment {
    private final String receiptNo;
    private final double totalTax;
    private final double credits;
    private final DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public TaxRecord(int id, Date createdDate, Date updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     Date assessmentDate, double assessedTax,
                     Date paymentDate, double paymentAmount,
                     String receiptNo, double totalTax, double credits) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome,
                assessmentDate, assessedTax,
                paymentDate, paymentAmount);
        if (isBlank(receiptNo)) {
            throw new TaxDataException("Receipt number must not be empty");
        }
        if (totalTax < 0) {
            throw new TaxDataException("Total tax must be non-negative");
        }
        if (credits < 0) {
            throw new TaxDataException("Credits must be non-negative");
        }
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
        this.credits = credits;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public double getCredits() {
        return credits;
    }

    public double computeTax() {
        double computed = (getSalary() * getRate()) - credits;
        return Math.max(0, computed);
    }

    public String formattedComputation() {
        return decimalFormat.format(computeTax());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", TaxRecord{" +
                "receiptNo='" + receiptNo + '\'' +
                ", totalTax=" + totalTax +
                ", credits=" + credits +
                ", computed=" + formattedComputation() +
                '}';
    }
}

