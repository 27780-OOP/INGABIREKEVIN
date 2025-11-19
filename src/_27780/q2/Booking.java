package _27780.q2;

import java.util.Date;

public class Booking extends Passenger {
    private final Date bookingDate;
    private final String seatNumber;
    private final String travelClass;

    public Booking(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   Date bookingDate, String seatNumber, String travelClass) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact);
        if (bookingDate == null) {
            throw new IllegalArgumentException("Booking date must not be null");
        }
        if (isBlank(seatNumber)) {
            throw new IllegalArgumentException("Seat number must not be empty");
        }
        if (travelClass == null || !(travelClass.equalsIgnoreCase("Economy")
                || travelClass.equalsIgnoreCase("Business")
                || travelClass.equalsIgnoreCase("First"))) {
            throw new IllegalArgumentException("Travel class must be Economy, Business, or First");
        }
        this.bookingDate = new Date(bookingDate.getTime());
        this.seatNumber = seatNumber;
        this.travelClass = travelClass;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public Date getBookingDate() {
        return new Date(bookingDate.getTime());
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getTravelClass() {
        return travelClass;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Booking{" +
                "bookingDate=" + bookingDate +
                ", seatNumber='" + seatNumber + '\'' +
                ", travelClass='" + travelClass + '\'' +
                '}';
    }
}

