package _27780.q2;

import java.util.Date;

public class Flight extends Airline {
    private final String flightNumber;
    private final String departure;
    private final String destination;
    private final double baseFare;

    public Flight(int id, Date createdDate, Date updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail);
        if (isBlank(flightNumber) || isBlank(departure) || isBlank(destination)) {
            throw new IllegalArgumentException("Flight details must not be empty");
        }
        if (baseFare <= 0) {
            throw new IllegalArgumentException("Base fare must be greater than 0");
        }
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.baseFare = baseFare;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getDeparture() {
        return departure;
    }

    public String getDestination() {
        return destination;
    }

    public double getBaseFare() {
        return baseFare;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Flight{" +
                "flightNumber='" + flightNumber + '\'' +
                ", departure='" + departure + '\'' +
                ", destination='" + destination + '\'' +
                ", baseFare=" + baseFare +
                '}';
    }
}

