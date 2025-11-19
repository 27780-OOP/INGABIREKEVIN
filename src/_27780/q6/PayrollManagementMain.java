package _27780.q6;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class PayrollManagementMain {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("=== Payroll Management System ===");
            String employeeName = prompt(scanner, "Enter employee full name: ");
            String position = prompt(scanner, "Enter employee position: ");
            double baseSalary = Double.parseDouble(prompt(scanner, "Enter base salary: "));
            int month = Integer.parseInt(prompt(scanner, "Enter payroll month (1-12): "));
            int year = Integer.parseInt(prompt(scanner, "Enter payroll year: "));
            double overtimeHours = Double.parseDouble(prompt(scanner, "Enter overtime hours: "));
            double overtimeRate = Double.parseDouble(prompt(scanner, "Enter overtime rate: "));
            double bonus = Double.parseDouble(prompt(scanner, "Enter bonus amount: "));
            double loanDeduction = Double.parseDouble(prompt(scanner, "Enter loan deduction: "));
            Date issueDate = parseDate(scanner, "Enter payslip issue date (yyyy-MM-dd): ");

            Date now = new Date();
            double basicPay = baseSalary;
            double transportAllowance = 5000;
            double housingAllowance = 10000;
            double rssbContribution = basicPay * 0.05;
            double payeTax = basicPay * 0.2;
            double totalAllowance = (overtimeHours * overtimeRate) + bonus + transportAllowance + housingAllowance;
            double grossSalary = basicPay + totalAllowance;
            double totalDeductions = rssbContribution + payeTax + loanDeduction;
            double netSalary = grossSalary - totalDeductions;

            Payslip payslip = new Payslip(
                    6, now, now,
                    "Tech Corp", "TC1", "12345678", "payroll@techcorp.com",
                    "Finance", "FIN", "Alice Manager",
                    1001, employeeName, position, baseSalary, true,
                    month, year, now, now,
                    basicPay, transportAllowance, housingAllowance,
                    rssbContribution, payeTax, loanDeduction,
                    overtimeHours, overtimeRate, bonus,
                    grossSalary, totalDeductions, netSalary,
                    "PAY-" + System.currentTimeMillis(), issueDate
            );

            System.out.println("27780 " + payslip);
            System.out.println("27780 " + payslip.generatePayslip());
        } catch (IllegalArgumentException ex) {
            System.out.println("27780 Invalid input: " + ex.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static String prompt(Scanner scanner, String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private static Date parseDate(Scanner scanner, String message) {
        while (true) {
            try {
                return DATE_FORMAT.parse(prompt(scanner, message));
            } catch (ParseException ex) {
                System.out.println("Invalid date. Please use yyyy-MM-dd format.");
            }
        }
    }
}

