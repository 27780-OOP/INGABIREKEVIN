package _27780.q6;

import java.util.Date;

public class Organization extends Entity {
    private final String orgName;
    private final String orgCode;
    private final String rssbNumber;
    private final String contactEmail;

    public Organization(int id, Date createdDate, Date updatedDate,
                        String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (isBlank(orgName)) {
            throw new IllegalArgumentException("Organization name must not be empty");
        }
        if (orgCode == null || orgCode.length() < 3) {
            throw new IllegalArgumentException("Organization code must have at least 3 characters");
        }
        if (rssbNumber == null || !rssbNumber.matches("\\d{8}")) {
            throw new IllegalArgumentException("RSSB number must be 8 digits");
        }
        if (contactEmail == null || !contactEmail.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) {
            throw new IllegalArgumentException("Invalid contact email");
        }
        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getOrgName() {
        return orgName;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public String getRssbNumber() {
        return rssbNumber;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Organization{" +
                "orgName='" + orgName + '\'' +
                ", orgCode='" + orgCode + '\'' +
                ", rssbNumber='" + rssbNumber + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                '}';
    }
}

