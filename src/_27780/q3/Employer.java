package _27780.q3;

import java.util.Date;

public class Employer extends Taxpayer {
    private final String employerName;
    private final String employerTIN;
    private final String contact;

    public Employer(int id, Date createdDate, Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address);
        if (isBlank(employerName)) {
            throw new TaxDataException("Employer name must not be empty");
        }
        if (employerTIN == null || !employerTIN.matches("\\d{9}")) {
            throw new TaxDataException("Employer TIN must be 9 digits");
        }
        if (contact == null || !contact.matches("\\d{10}")) {
            throw new TaxDataException("Contact must be a 10-digit phone number");
        }
        this.employerName = employerName;
        this.employerTIN = employerTIN;
        this.contact = contact;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getEmployerName() {
        return employerName;
    }

    public String getEmployerTIN() {
        return employerTIN;
    }

    public String getContact() {
        return contact;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Employer{" +
                "employerName='" + employerName + '\'' +
                ", employerTIN='" + employerTIN + '\'' +
                ", contact='" + contact + '\'' +
                '}';
    }
}

