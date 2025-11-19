package _27780.q1;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class StockManagementMain {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("=== Stock Management System ===");
            String productName = prompt(scanner, "Enter product name: ");
            double unitPrice = Double.parseDouble(prompt(scanner, "Enter unit price: "));
            int stockLimit = Integer.parseInt(prompt(scanner, "Enter stock limit: "));
            int quantityAvailable = Integer.parseInt(prompt(scanner, "Enter current quantity available: "));

            Date saleDate = parseDate(scanner, "Enter sale date (yyyy-MM-dd): ");
            int soldQuantity = Integer.parseInt(prompt(scanner, "Enter sold quantity: "));
            String customerName = prompt(scanner, "Enter customer name: ");

            int reorderLevel = Integer.parseInt(prompt(scanner, "Enter reorder level: "));

            Date now = new Date();
            StockReport report = new StockReport(
                    1, now, now,
                    "Central Warehouse", "Kigali", "0781234567",
                    "Electronics", "ELE123",
                    "Prime Supplies", "prime@supplies.com", "0723456789",
                    productName, unitPrice, stockLimit,
                    quantityAvailable, reorderLevel,
                    now, Math.max(quantityAvailable, 10), "Prime Supplies",
                    saleDate, soldQuantity, customerName,
                    quantityAvailable + soldQuantity, unitPrice * quantityAvailable,
                    now, "Auto-generated summary"
            );

            System.out.println("27780 " + report);
            System.out.println("27780 " + report.generateReport());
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

