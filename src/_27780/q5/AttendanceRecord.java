package _27780.q5;

import java.util.Date;

public class AttendanceRecord extends ClassSession {
    private final String recordStudentId;
    private final String sessionId;
    private final String status;

    public AttendanceRecord(int id, Date createdDate, Date updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            Date sessionDate, String topic,
                            String recordStudentId, String sessionId, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic);
        if (isBlank(recordStudentId) || isBlank(sessionId)) {
            throw new IllegalArgumentException("Student ID and session ID must not be empty");
        }
        if (status == null || !(status.equalsIgnoreCase("Present") || status.equalsIgnoreCase("Absent"))) {
            throw new IllegalArgumentException("Status must be Present or Absent");
        }
        this.recordStudentId = recordStudentId;
        this.sessionId = sessionId;
        this.status = status;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public String getRecordStudentId() {
        return recordStudentId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", AttendanceRecord{" +
                "recordStudentId='" + recordStudentId + '\'' +
                ", sessionId='" + sessionId + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

