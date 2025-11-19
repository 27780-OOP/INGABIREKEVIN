package _27780.q6;

import java.util.Date;

public class PayrollPeriod extends Employee {
    private final int month;
    private final int year;
    private final Date startDate;
    private final Date endDate;

    public PayrollPeriod(int id, Date createdDate, Date updatedDate,
                         String orgName, String orgCode, String rssbNumber, String contactEmail,
                         String deptName, String deptCode, String managerName,
                         int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                         int month, int year, Date startDate, Date endDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered);
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12");
        }
        if (year < 2000) {
            throw new IllegalArgumentException("Year must be 2000 or later");
        }
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Payroll period dates must not be null");
        }
        this.month = month;
        this.year = year;
        this.startDate = new Date(startDate.getTime());
        this.endDate = new Date(endDate.getTime());
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public Date getStartDate() {
        return new Date(startDate.getTime());
    }

    public Date getEndDate() {
        return new Date(endDate.getTime());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", PayrollPeriod{" +
                "month=" + month +
                ", year=" + year +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }
}

