package _27780.q2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class FlightBookingMain {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("=== Flight Booking System ===");
            String flightNumber = prompt(scanner, "Enter flight number: ");
            String departure = prompt(scanner, "Enter departure city: ");
            String destination = prompt(scanner, "Enter destination city: ");
            double baseFare = Double.parseDouble(prompt(scanner, "Enter base fare: "));

            String passengerName = prompt(scanner, "Enter passenger name: ");
            int age = Integer.parseInt(prompt(scanner, "Enter passenger age: "));
            String gender = prompt(scanner, "Enter passenger gender (Male/Female/Other): ");
            String contact = prompt(scanner, "Enter passenger contact: ");

            Date bookingDate = parseDate(scanner, "Enter booking date (yyyy-MM-dd): ");

            Date now = new Date();
            Ticket ticket = new Ticket(
                    2, now, now,
                    "Kigali International", "KGL", "Kigali",
                    "SkyAir", "SKY", "service@skyair.com",
                    flightNumber, departure, destination, baseFare,
                    "Captain Joe", "LIC9988", 6,
                    "Alice Crew", "Lead", "Day",
                    passengerName, age, gender, contact,
                    bookingDate, "12A", "Economy",
                    now, "Card", baseFare,
                    "TKT-" + System.currentTimeMillis(), now
            );

            System.out.println("27780 " + ticket);
            System.out.println("27780 Fare: " + ticket.formattedFare());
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

