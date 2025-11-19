package _27780.q3;

import java.util.Date;

public class Employee extends Employer {
    private final String employeeName;
    private final double salary;
    private final String employeeTIN;

    public Employee(int id, Date createdDate, Date updatedDate,
                    String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String employeeTIN) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact);
        if (isBlank(employeeName)) {
            throw new TaxDataException("Employee name must not be empty");
        }
        if (salary <= 0) {
            throw new TaxDataException("Salary must be greater than 0");
        }
        if (employeeTIN == null || !employeeTIN.matches("\\d{9}")) {
            throw new TaxDataException("Employee TIN must be 9 digits");
        }
        this.employeeName = employeeName;
        this.salary = salary;
        this.employeeTIN = employeeTIN;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public String getEmployeeTIN() {
        return employeeTIN;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Employee{" +
                "employeeName='" + employeeName + '\'' +
                ", salary=" + salary +
                ", employeeTIN='" + employeeTIN + '\'' +
                '}';
    }
}

