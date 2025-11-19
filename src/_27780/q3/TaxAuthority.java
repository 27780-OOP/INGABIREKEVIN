package _27780.q3;

import java.util.Date;

public class TaxAuthority extends Entity {
    private final String authorityName;
    private final String region;
    private final String email;

    public TaxAuthority(int id, Date createdDate, Date updatedDate,
                        String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        if (isBlank(authorityName) || isBlank(region)) {
            throw new TaxDataException("Authority name and region must not be empty");
        }
        if (email == null || !email.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) {
            throw new TaxDataException("Invalid email for tax authority");
        }
        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getAuthorityName() {
        return authorityName;
    }

    public String getRegion() {
        return region;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", TaxAuthority{" +
                "authorityName='" + authorityName + '\'' +
                ", region='" + region + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

