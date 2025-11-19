package _27780.q6;

import java.text.DecimalFormat;
import java.util.Date;

public final class Payslip extends Payroll {
    private final String payslipNumber;
    private final Date issueDate;
    private final DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public Payslip(int id, Date createdDate, Date updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, Date startDate, Date endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary,
                   String payslipNumber, Date issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary);
        if (isBlank(payslipNumber)) {
            throw new IllegalArgumentException("Payslip number must not be empty");
        }
        if (issueDate == null) {
            throw new IllegalArgumentException("Issue date must not be null");
        }
        this.payslipNumber = payslipNumber;
        this.issueDate = new Date(issueDate.getTime());
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getPayslipNumber() {
        return payslipNumber;
    }

    public Date getIssueDate() {
        return new Date(issueDate.getTime());
    }

    public String generatePayslip() {
        double rssb = getRssbContribution();
        double paye = getPayeTax();
        double net = getNetSalary();
        double summary = rssb + paye + net;
        return "Payslip#" + payslipNumber +
                " issued " + issueDate +
                " | RSSB: " + decimalFormat.format(rssb) +
                ", PAYE: " + decimalFormat.format(paye) +
                ", Net Salary: " + decimalFormat.format(net) +
                ", Total Payout: " + decimalFormat.format(summary);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Payslip{" +
                "payslipNumber='" + payslipNumber + '\'' +
                ", issueDate=" + issueDate +
                '}';
    }
}

