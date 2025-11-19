package _27780.q5;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class AttendanceManagementMain {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("=== Attendance Management System ===");
            String studentName = prompt(scanner, "Enter student name: ");
            String studentId = prompt(scanner, "Enter student ID: ");
            int age = Integer.parseInt(prompt(scanner, "Enter student age: "));
            int totalPresent = Integer.parseInt(prompt(scanner, "Enter total present sessions: "));
            int totalAbsent = Integer.parseInt(prompt(scanner, "Enter total absent sessions: "));
            int totalSessions = Integer.parseInt(prompt(scanner, "Enter total sessions: "));
            Date reportDate = parseDate(scanner, "Enter report date (yyyy-MM-dd): ");

            Date now = new Date();
            AttendanceSummary summary = new AttendanceSummary(
                    5, now, now,
                    "Tech Institute", "TI1", "Kigali",
                    "Computer Science", "Dr. Smith",
                    "Java Programming", "CS101", 3,
                    "John Instructor", "john@ti.com", "0781234567",
                    studentName, studentId, age,
                    now, "OOP Concepts",
                    studentId, "S1", "Present",
                    now, "Medical leave", true,
                    reportDate, totalPresent, totalAbsent, totalSessions
            );

            System.out.println("27780 " + summary);
            System.out.println("27780 " + summary.generateSummary());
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

