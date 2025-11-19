package _27780.q1;

import java.util.Date;

public class Warehouse extends Entity {
    private final String warehouseName;
    private final String location;
    private final String contactNumber;

    public Warehouse(int id, Date createdDate, Date updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        if (isBlank(warehouseName) || isBlank(location)) {
            throw new IllegalArgumentException("Warehouse name and location must not be empty");
        }
        if (contactNumber == null || !contactNumber.matches("\\d{10}")) {
            throw new IllegalArgumentException("Contact number must be 10 digits");
        }
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public String getLocation() {
        return location;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Warehouse{" +
                "warehouseName='" + warehouseName + '\'' +
                ", location='" + location + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                '}';
    }
}

