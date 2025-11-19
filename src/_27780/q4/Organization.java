package _27780.q4;

import java.util.Date;

public class Organization extends Entity {
    private final String orgName;
    private final String address;
    private final String contactEmail;

    public Organization(int id, Date createdDate, Date updatedDate,
                        String orgName, String address, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (isBlank(orgName) || isBlank(address)) {
            throw new IllegalArgumentException("Organization name and address must not be empty");
        }
        if (contactEmail == null || !contactEmail.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) {
            throw new IllegalArgumentException("Invalid organization email");
        }
        this.orgName = orgName;
        this.address = address;
        this.contactEmail = contactEmail;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getOrgName() {
        return orgName;
    }

    public String getAddress() {
        return address;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Organization{" +
                "orgName='" + orgName + '\'' +
                ", address='" + address + '\'' +
                ", contactEmail='" + contactEmail + '\'' +
                '}';
    }
}

