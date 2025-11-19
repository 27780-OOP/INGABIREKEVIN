package _27780.q6;

import java.util.Date;

public class Payroll extends Allowance {
    private final double grossSalary;
    private final double totalDeductions;
    private final double netSalary;

    public Payroll(int id, Date createdDate, Date updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, Date startDate, Date endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus);
        double expectedAllowance = computeAllowanceValue();
        double expectedGross = getBasicPay() + expectedAllowance;
        double expectedTotalDeductions = getRssbContribution() + getPayeTax() + getLoanDeduction();
        double expectedNet = expectedGross - expectedTotalDeductions;

        if (Math.abs(grossSalary - expectedGross) > 0.01) {
            throw new IllegalArgumentException("Gross salary must equal basic pay plus allowances");
        }
        if (Math.abs(totalDeductions - expectedTotalDeductions) > 0.01) {
            throw new IllegalArgumentException("Total deductions must equal sum of RSSB, PAYE, and loan deduction");
        }
        if (Math.abs(netSalary - expectedNet) > 0.01) {
            throw new IllegalArgumentException("Net salary must equal gross salary minus deductions");
        }
        this.grossSalary = grossSalary;
        this.totalDeductions = totalDeductions;
        this.netSalary = netSalary;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getTotalDeductions() {
        return totalDeductions;
    }

    public double getNetSalary() {
        return netSalary;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Payroll{" +
                "grossSalary=" + grossSalary +
                ", totalDeductions=" + totalDeductions +
                ", netSalary=" + netSalary +
                '}';
    }
}

