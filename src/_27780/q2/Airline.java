package _27780.q2;

import java.util.Date;

public class Airline extends Airport {
    private final String airlineName;
    private final String airlineCode;
    private final String contactEmail;

    public Airline(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, code, location);
        if (isBlank(airlineName)) {
            throw new IllegalArgumentException("Airline name must not be empty");
        }
        if (airlineCode == null || !airlineCode.matches("[A-Za-z]{2,4}")) {
            throw new IllegalArgumentException("Airline code must be 2 to 4 letters");
        }
        if (contactEmail == null || !contactEmail.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) {
            throw new IllegalArgumentException("Invalid airline email");
        }
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.contactEmail = contactEmail;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getAirlineName() {
        return airlineName;
    }

    public String getAirlineCode() {
        return airlineCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Airline{" +
                "airlineName='" + airlineName + '\'' +
                ", airlineCode='" + airlineCode + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                '}';
    }
}

