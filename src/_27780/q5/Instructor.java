package _27780.q5;

import java.util.Date;

public class Instructor extends Course {
    private final String instructorName;
    private final String email;
    private final String phone;

    public Instructor(int id, Date createdDate, Date updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits);
        if (isBlank(instructorName)) {
            throw new IllegalArgumentException("Instructor name must not be empty");
        }
        if (email == null || !email.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) {
            throw new IllegalArgumentException("Invalid instructor email");
        }
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Instructor phone must be 10 digits");
        }
        this.instructorName = instructorName;
        this.email = email;
        this.phone = phone;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getInstructorName() {
        return instructorName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Instructor{" +
                "instructorName='" + instructorName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}

