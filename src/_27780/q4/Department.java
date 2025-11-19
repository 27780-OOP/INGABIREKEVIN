package _27780.q4;

import java.util.Date;

public class Department extends Organization {
    private final String deptName;
    private final String deptCode;

    public Department(int id, Date createdDate, Date updatedDate,
                      String orgName, String address, String contactEmail,
                      String deptName, String deptCode) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail);
        if (isBlank(deptName)) {
            throw new IllegalArgumentException("Department name must not be empty");
        }
        if (deptCode == null || deptCode.length() < 3 || !deptCode.matches("[A-Za-z0-9]+")) {
            throw new IllegalArgumentException("Department code must be alphanumeric with at least 3 characters");
        }
        this.deptName = deptName;
        this.deptCode = deptCode;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Department{" +
                "deptName='" + deptName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                '}';
    }
}

