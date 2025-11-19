package _27780.q1;

import java.util.Date;

public class Category extends Warehouse {
    private final String categoryName;
    private final String categoryCode;

    public Category(int id, Date createdDate, Date updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        if (isBlank(categoryName)) {
            throw new IllegalArgumentException("Category name must not be empty");
        }
        if (categoryCode == null || categoryCode.length() < 3 || !categoryCode.matches("[A-Za-z0-9]+")) {
            throw new IllegalArgumentException("Category code must be alphanumeric with at least 3 characters");
        }
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Category{" +
                "categoryName='" + categoryName + '\'' +
                ", categoryCode='" + categoryCode + '\'' +
                '}';
    }
}

