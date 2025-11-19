package _27780.q2;

import java.util.Date;

public class Airport extends Entity {
    private final String airportName;
    private final String code;
    private final String location;

    public Airport(int id, Date createdDate, Date updatedDate,
                   String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        if (isBlank(airportName) || isBlank(location)) {
            throw new IllegalArgumentException("Airport name and location must not be empty");
        }
        if (code == null || !code.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Airport code must be three uppercase letters");
        }
        this.airportName = airportName;
        this.code = code;
        this.location = location;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getAirportName() {
        return airportName;
    }

    public String getCode() {
        return code;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Airport{" +
                "airportName='" + airportName + '\'' +
                ", code='" + code + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}

