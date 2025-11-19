package _27780.q3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TaxAdministrationMain {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("=== Tax Administration System ===");
            String employeeName = prompt(scanner, "Enter employee name: ");
            double salary = Double.parseDouble(prompt(scanner, "Enter monthly salary: "));
            String employeeTin = prompt(scanner, "Enter employee TIN (9 digits): ");

            double paymentAmount = Double.parseDouble(prompt(scanner, "Enter payment amount: "));
            Date paymentDate = parseDate(scanner, "Enter payment date (yyyy-MM-dd): ");

            Date now = new Date();
            TaxRecord record = new TaxRecord(
                    3, now, now,
                    "RRA", "Kigali", "info@rra.gov.rw",
                    "PAYE", 0.15, "PAY123",
                    "123456789", "Acme Taxpayer", "Kigali",
                    "Acme Employers", "987654321", "0781234567",
                    employeeName, salary, employeeTin,
                    "November", salary * 12,
                    now, salary * 0.15,
                    paymentDate, paymentAmount,
                    "REC-" + System.currentTimeMillis(), paymentAmount, 100
            );

            System.out.println("27780 " + record);
            System.out.println("27780 Tax Due: " + record.formattedComputation());
        } catch (TaxDataException | IllegalArgumentException ex) {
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

