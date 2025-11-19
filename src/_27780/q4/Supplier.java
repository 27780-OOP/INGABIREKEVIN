package _27780.q4;

import java.util.Date;

public class Supplier extends Department {
    private final String supplierName;
    private final String supplierTIN;
    private final String contact;

    public Supplier(int id, Date createdDate, Date updatedDate,
                    String orgName, String address, String contactEmail,
                    String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode);
        if (isBlank(supplierName)) {
            throw new IllegalArgumentException("Supplier name must not be empty");
        }
        if (supplierTIN == null || !supplierTIN.matches("\\d{9}")) {
            throw new IllegalArgumentException("Supplier TIN must be 9 digits");
        }
        if (contact == null || !contact.matches("\\d{10}")) {
            throw new IllegalArgumentException("Supplier contact must be a valid 10-digit phone number");
        }
        this.supplierName = supplierName;
        this.supplierTIN = supplierTIN;
        this.contact = contact;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getSupplierTIN() {
        return supplierTIN;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Supplier{" +
                "supplierName='" + supplierName + '\'' +
                ", supplierTIN='" + supplierTIN + '\'' +
                ", contact='" + contact + '\'' +
                '}';
    }
}

