package _27780.q6;

import java.util.Date;

public class Employee extends Department {
    private final int employeeID;
    private final String fullName;
    private final String position;
    private final double baseSalary;
    private final boolean rssbRegistered;

    public Employee(int id, Date createdDate, Date updatedDate,
                    String orgName, String orgCode, String rssbNumber, String contactEmail,
                    String deptName, String deptCode, String managerName,
                    int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName);
        if (employeeID < 1000) {
            throw new IllegalArgumentException("Employee ID must be at least 1000");
        }
        if (isBlank(fullName) || isBlank(position)) {
            throw new IllegalArgumentException("Employee name and position must not be empty");
        }
        if (baseSalary <= 0) {
            throw new IllegalArgumentException("Base salary must be greater than 0");
        }
        this.employeeID = employeeID;
        this.fullName = fullName;
        this.position = position;
        this.baseSalary = baseSalary;
        this.rssbRegistered = rssbRegistered;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPosition() {
        return position;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public boolean isRssbRegistered() {
        return rssbRegistered;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Employee{" +
                "employeeID=" + employeeID +
                ", fullName='" + fullName + '\'' +
                ", position='" + position + '\'' +
                ", baseSalary=" + baseSalary +
                ", rssbRegistered=" + rssbRegistered +
                '}';
    }
}

