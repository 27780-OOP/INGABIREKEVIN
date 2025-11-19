package _27780.q6;

import java.util.Date;

public class Department extends Organization {
    private final String deptName;
    private final String deptCode;
    private final String managerName;

    public Department(int id, Date createdDate, Date updatedDate,
                      String orgName, String orgCode, String rssbNumber, String contactEmail,
                      String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);
        if (isBlank(deptName) || isBlank(managerName)) {
            throw new IllegalArgumentException("Department name and manager must not be empty");
        }
        if (deptCode == null || deptCode.length() < 3) {
            throw new IllegalArgumentException("Department code must have at least 3 characters");
        }
        this.deptName = deptName;
        this.deptCode = deptCode;
        this.managerName = managerName;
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

    public String getManagerName() {
        return managerName;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Department{" +
                "deptName='" + deptName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", managerName='" + managerName + '\'' +
                '}';
    }
}

