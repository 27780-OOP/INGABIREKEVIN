package _27780.q3;

import java.util.Date;

public class Taxpayer extends TaxCategory {
    private final String tin;
    private final String taxpayerName;
    private final String address;

    public Taxpayer(int id, Date createdDate, Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code);
        if (tin == null || !tin.matches("\\d{9}")) {
            throw new TaxDataException("TIN must be 9 digits");
        }
        if (isBlank(taxpayerName) || isBlank(address)) {
            throw new TaxDataException("Taxpayer name and address must not be empty");
        }
        this.tin = tin;
        this.taxpayerName = taxpayerName;
        this.address = address;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getTin() {
        return tin;
    }

    public String getTaxpayerName() {
        return taxpayerName;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Taxpayer{" +
                "tin='" + tin + '\'' +
                ", taxpayerName='" + taxpayerName + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

