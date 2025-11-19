package _27780.q3;

import java.util.Date;

public class TaxAssessment extends TaxDeclaration {
    private final Date assessmentDate;
    private final double assessedTax;

    public TaxAssessment(int id, Date createdDate, Date updatedDate,
                         String authorityName, String region, String email,
                         String categoryName, double rate, String code,
                         String tin, String taxpayerName, String address,
                         String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String employeeTIN,
                         String declarationMonth, double totalIncome,
                         Date assessmentDate, double assessedTax) {
        super(id, createdDate, updatedDate, authorityName, region, email,
                categoryName, rate, code,
                tin, taxpayerName, address,
                employerName, employerTIN, contact,
                employeeName, salary, employeeTIN,
                declarationMonth, totalIncome);
        if (assessmentDate == null) {
            throw new TaxDataException("Assessment date must not be null");
        }
        if (assessedTax < 0) {
            throw new TaxDataException("Assessed tax must be non-negative");
        }
        this.assessmentDate = new Date(assessmentDate.getTime());
        this.assessedTax = assessedTax;
    }

    public Date getAssessmentDate() {
        return new Date(assessmentDate.getTime());
    }

    public double getAssessedTax() {
        return assessedTax;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", TaxAssessment{" +
                "assessmentDate=" + assessmentDate +
                ", assessedTax=" + assessedTax +
                '}';
    }
}

