package _27780.q2;

import java.util.Date;

public class CabinCrew extends Pilot {
    private final String crewName;
    private final String role;
    private final String shift;

    public CabinCrew(int id, Date createdDate, Date updatedDate,
                     String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears);
        if (isBlank(crewName) || isBlank(role)) {
            throw new IllegalArgumentException("Crew name and role must not be empty");
        }
        if (shift == null || !(shift.equalsIgnoreCase("Day") || shift.equalsIgnoreCase("Night"))) {
            throw new IllegalArgumentException("Shift must be Day or Night");
        }
        this.crewName = crewName;
        this.role = role;
        this.shift = shift;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getCrewName() {
        return crewName;
    }

    public String getRole() {
        return role;
    }

    public String getShift() {
        return shift;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", CabinCrew{" +
                "crewName='" + crewName + '\'' +
                ", role='" + role + '\'' +
                ", shift='" + shift + '\'' +
                '}';
    }
}

