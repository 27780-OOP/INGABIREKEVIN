package _27780.q4;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class ProcurementManagementMain {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("=== Procurement Management System ===");
            String supplierName = prompt(scanner, "Enter supplier name: ");
            String supplierTin = prompt(scanner, "Enter supplier TIN (9 digits): ");
            String supplierPhone = prompt(scanner, "Enter supplier phone (10 digits): ");
            String productName = prompt(scanner, "Enter product name: ");
            double unitPrice = Double.parseDouble(prompt(scanner, "Enter unit price: "));
            int quantity = Integer.parseInt(prompt(scanner, "Enter quantity: "));
            double invoiceAmount = Double.parseDouble(prompt(scanner, "Enter invoice amount: "));
            Date orderDate = parseDate(scanner, "Enter order date (yyyy-MM-dd): ");

            Date now = new Date();
            ProcurementReport report = new ProcurementReport(
                    4, now, now,
                    "Global Org", "Kigali", "info@global.org",
                    "Supply", "SUP123",
                    supplierName, supplierTin, supplierPhone,
                    productName, unitPrice, quantity,
                    "PO-" + System.currentTimeMillis(), orderDate, unitPrice * quantity,
                    now, "Logistics Team",
                    "Inspector Jane", "Passed", "Goods verified",
                    "INV-USER", invoiceAmount,
                    now, "Monthly summary"
            );

            List<Invoice> invoices = new ArrayList<>();
            invoices.add(report);
            invoices.add(new Invoice(
                    5, now, now,
                    "Global Org", "Kigali", "info@global.org",
                    "Supply", "SUP123",
                    supplierName, supplierTin, supplierPhone,
                    productName, unitPrice, quantity,
                    "PO-STATIC-1", orderDate, unitPrice * quantity,
                    now, "Logistics Team",
                    "Inspector Jane", "Passed", "Goods verified",
                    "INV-1001", invoiceAmount * 0.8
            ));
            invoices.add(new Invoice(
                    6, now, now,
                    "Global Org", "Kigali", "info@global.org",
                    "Supply", "SUP123",
                    supplierName, supplierTin, supplierPhone,
                    productName, unitPrice, quantity,
                    "PO-STATIC-2", orderDate, unitPrice * quantity,
                    now, "Logistics Team",
                    "Inspector Jane", "Passed", "Goods verified",
                    "INV-1002", invoiceAmount * 1.2
            ));

            System.out.println("27780 " + report);
            System.out.println("27780 Total Invoice Amounts: " + report.formattedTotal(invoices));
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

