package _27780.q5;

import java.util.Date;

public class Department extends Institution {
    private final String departmentName;
    private final String departmentHead;

    public Department(int id, Date createdDate, Date updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead) {
        super(id, createdDate, updatedDate, institutionName, code, address);
        if (isBlank(departmentName) || isBlank(departmentHead)) {
            throw new IllegalArgumentException("Department name and head must not be empty");
        }
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Department{" +
                "departmentName='" + departmentName + '\'' +
                ", departmentHead='" + departmentHead + '\'' +
                '}';
    }
}

