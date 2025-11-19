package _27780.q3;

import java.util.Date;

public class TaxCategory extends TaxAuthority {
    private final String categoryName;
    private final double rate;
    private final String code;

    public TaxCategory(int id, Date createdDate, Date updatedDate,
                       String authorityName, String region, String email,
                       String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate, authorityName, region, email);
        if (isBlank(categoryName)) {
            throw new TaxDataException("Category name must not be empty");
        }
        if (rate <= 0) {
            throw new TaxDataException("Rate must be greater than 0");
        }
        if (code == null || code.length() < 3) {
            throw new TaxDataException("Code must have at least 3 characters");
        }
        this.categoryName = categoryName;
        this.rate = rate;
        this.code = code;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getCategoryName() {
        return categoryName;
    }

    public double getRate() {
        return rate;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", TaxCategory{" +
                "categoryName='" + categoryName + '\'' +
                ", rate=" + rate +
                ", code='" + code + '\'' +
                '}';
    }
}

