package _27780.q5;

import java.util.Date;

public class Student extends Instructor {
    private final String studentName;
    private final String studentID;
    private final int age;

    public Student(int id, Date createdDate, Date updatedDate,
                   String institutionName, String code, String address,
                   String departmentName, String departmentHead,
                   String courseName, String courseCode, int credits,
                   String instructorName, String email, String phone,
                   String studentName, String studentID, int age) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone);
        if (isBlank(studentName) || isBlank(studentID)) {
            throw new IllegalArgumentException("Student name and ID must not be empty");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0");
        }
        this.studentName = studentName;
        this.studentID = studentID;
        this.age = age;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentID() {
        return studentID;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Student{" +
                "studentName='" + studentName + '\'' +
                ", studentID='" + studentID + '\'' +
                ", age=" + age +
                '}';
    }
}

