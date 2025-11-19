package _27780.q5;

import java.util.Date;

public class LeaveRequest extends AttendanceRecord {
    private final Date requestDate;
    private final String reason;
    private final boolean approved;

    public LeaveRequest(int id, Date createdDate, Date updatedDate,
                        String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        Date sessionDate, String topic,
                        String recordStudentId, String sessionId, String status,
                        Date requestDate, String reason, boolean approved) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic,
                recordStudentId, sessionId, status);
        if (requestDate == null) {
            throw new IllegalArgumentException("Request date must not be null");
        }
        if (isBlank(reason)) {
            throw new IllegalArgumentException("Reason must not be empty");
        }
        this.requestDate = new Date(requestDate.getTime());
        this.reason = reason;
        this.approved = approved;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public Date getRequestDate() {
        return new Date(requestDate.getTime());
    }

    public String getReason() {
        return reason;
    }

    public boolean isApproved() {
        return approved;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", LeaveRequest{" +
                "requestDate=" + requestDate +
                ", reason='" + reason + '\'' +
                ", approved=" + approved +
                '}';
    }
}

