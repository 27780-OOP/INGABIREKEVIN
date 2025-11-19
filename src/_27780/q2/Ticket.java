package _27780.q2;

import java.text.DecimalFormat;
import java.util.Date;

public final class Ticket extends Payment {
    private final String ticketNumber;
    private final Date issueDate;
    private final DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public Ticket(int id, Date createdDate, Date updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  Date bookingDate, String seatNumber, String travelClass,
                  Date paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, Date issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid);
        if (isBlank(ticketNumber)) {
            throw new IllegalArgumentException("Ticket number must not be empty");
        }
        if (issueDate == null) {
            throw new IllegalArgumentException("Issue date must not be null");
        }
        this.ticketNumber = ticketNumber;
        this.issueDate = new Date(issueDate.getTime());
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public Date getIssueDate() {
        return new Date(issueDate.getTime());
    }

    public double calculateFare() {
        double taxes = getBaseFare() * 0.15;
        double discounts = 25.0;
        return getBaseFare() + taxes - discounts;
    }

    public String formattedFare() {
        return decimalFormat.format(calculateFare());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Ticket{" +
                "ticketNumber='" + ticketNumber + '\'' +
                ", issueDate=" + issueDate +
                ", totalFare=" + formattedFare() +
                '}';
    }
}

