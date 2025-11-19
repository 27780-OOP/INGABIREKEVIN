package _27780.q2;

import java.util.Date;

public class Payment extends Booking {
    private final Date paymentDate;
    private final String paymentMethod;
    private final double amountPaid;

    public Payment(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   Date bookingDate, String seatNumber, String travelClass,
                   Date paymentDate, String paymentMethod, double amountPaid) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass);
        if (paymentDate == null) {
            throw new IllegalArgumentException("Payment date must not be null");
        }
        if (isBlank(paymentMethod)) {
            throw new IllegalArgumentException("Payment method must not be empty");
        }
        if (amountPaid <= 0) {
            throw new IllegalArgumentException("Amount paid must be greater than 0");
        }
        this.paymentDate = new Date(paymentDate.getTime());
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public Date getPaymentDate() {
        return new Date(paymentDate.getTime());
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Payment{" +
                "paymentDate=" + paymentDate +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", amountPaid=" + amountPaid +
                '}';
    }
}

