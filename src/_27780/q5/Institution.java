package _27780.q5;

import java.util.Date;

public class Institution extends Entity {
    private final String institutionName;
    private final String code;
    private final String address;

    public Institution(int id, Date createdDate, Date updatedDate,
                       String institutionName, String code, String address) {
        super(id, createdDate, updatedDate);
        if (isBlank(institutionName) || isBlank(address)) {
            throw new IllegalArgumentException("Institution name and address must not be empty");
        }
        if (code == null || code.length() < 3) {
            throw new IllegalArgumentException("Institution code must have at least 3 characters");
        }
        this.institutionName = institutionName;
        this.code = code;
        this.address = address;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public String getCode() {
        return code;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Institution{" +
                "institutionName='" + institutionName + '\'' +
                ", code='" + code + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

