package _27780.q5;

import java.util.Date;

public class Course extends Department {
    private final String courseName;
    private final String courseCode;
    private final int credits;

    public Course(int id, Date createdDate, Date updatedDate,
                  String institutionName, String code, String address,
                  String departmentName, String departmentHead,
                  String courseName, String courseCode, int credits) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead);
        if (isBlank(courseName) || isBlank(courseCode)) {
            throw new IllegalArgumentException("Course name and code must not be empty");
        }
        if (credits <= 0) {
            throw new IllegalArgumentException("Credits must be greater than 0");
        }
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getCredits() {
        return credits;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Course{" +
                "courseName='" + courseName + '\'' +
                ", courseCode='" + courseCode + '\'' +
                ", credits=" + credits +
                '}';
    }
}

