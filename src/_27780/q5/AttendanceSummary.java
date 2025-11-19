package _27780.q5;

import java.text.DecimalFormat;
import java.util.Date;

public final class AttendanceSummary extends LeaveRequest {
    private final Date reportDate;
    private final int totalPresent;
    private final int totalAbsent;
    private final int totalSessions;
    private final DecimalFormat decimalFormat = new DecimalFormat("#0.00");

    public AttendanceSummary(int id, Date createdDate, Date updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             Date sessionDate, String topic,
                             String recordStudentId, String sessionId, String status,
                             Date requestDate, String reason, boolean approved,
                             Date reportDate, int totalPresent, int totalAbsent, int totalSessions) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic,
                recordStudentId, sessionId, status,
                requestDate, reason, approved);
        if (reportDate == null) {
            throw new IllegalArgumentException("Report date must not be null");
        }
        if (totalPresent < 0 || totalAbsent < 0) {
            throw new IllegalArgumentException("Attendance counts must be non-negative");
        }
        if (totalSessions <= 0) {
            throw new IllegalArgumentException("Total sessions must be greater than 0");
        }
        this.reportDate = new Date(reportDate.getTime());
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
        this.totalSessions = totalSessions;
    }

    public Date getReportDate() {
        return new Date(reportDate.getTime());
    }

    public int getTotalPresent() {
        return totalPresent;
    }

    public int getTotalAbsent() {
        return totalAbsent;
    }

    public int getTotalSessions() {
        return totalSessions;
    }

    public String generateSummary() {
        double percentage = ((double) totalPresent / totalSessions) * 100.0;
        return "Report Date: " + reportDate +
                ", Total Present: " + totalPresent +
                ", Total Absent: " + totalAbsent +
                ", Attendance%: " + decimalFormat.format(percentage);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", AttendanceSummary{" +
                "reportDate=" + reportDate +
                ", totalPresent=" + totalPresent +
                ", totalAbsent=" + totalAbsent +
                ", totalSessions=" + totalSessions +
                '}';
    }
}

