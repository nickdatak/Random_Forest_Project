package data;

import java.util.HashMap;
import java.util.Map;

/*
 Student Class
 (I explained why we need it during the meeting)
 Represents a single student with:
  - Student ID
  - Grades for all courses (from CurrentGrades.csv)
  - Student properties/attributes (from StudentInfo.csv) (as a HashMap we used them before, here it's the same thing)
  Handles "NG" (No Grade) values correctly.
 */


//A lot of code is copied from phase 2 which is not relevant here, so don't worry about it

public class student {

    private final String studentId;
    private final Map<String, Double> grades;

    private String quantumCoherenceThreshold;      //  Stable, Chaotic, Fractured, etc.
    private String symbioticNetworkCompatibility;   //  one, Harmonized
    private String astroTemporalDriftResistance;    //  1,2,3
    private Double psionicInterferenceTolerance;    // some numbers idk what they mean
    private String bioLuminalTransmission;          // colors .

    public student(String studentId) {
        this.studentId = studentId;
        this.grades = new HashMap<>();
    }

    public void addGrade(String courseName, Double grade) {
        grades.put(courseName, grade);
    }

    public Double getGrade(String courseName) {
        return grades.get(courseName);
    }

    public boolean hasGrade(String courseName) {
        Double grade = grades.get(courseName);
        return grade != null;
    }

    public Map<String, Double> getAllGrades() {
        return new HashMap<>(grades);  // Return copy to prevent modification (we had explanation why we should do that during the lecture)
    }

    public double calculateAverageGrade() {
        double sum = 0.0;
        int count = 0;
        for (Double grade : grades.values()) {
            if (grade != null) {
                sum += grade;
                count++;
            }
        }
        return count > 0 ? sum / count : 0.0;
    }

    //getters and setters
    public String getStudentId() {
        return studentId;
    }

    public String getQuantumCoherenceThreshold() {
        return quantumCoherenceThreshold;
    }

    public void setQuantumCoherenceThreshold(String quantumCoherenceThreshold) {
        this.quantumCoherenceThreshold = quantumCoherenceThreshold;
    }

    public String getSymbioticNetworkCompatibility() {
        return symbioticNetworkCompatibility;
    }

    public void setSymbioticNetworkCompatibility(String symbioticNetworkCompatibility) {
        this.symbioticNetworkCompatibility = symbioticNetworkCompatibility;
    }

    public String getAstroTemporalDriftResistance() {
        return astroTemporalDriftResistance;
    }

    public void setAstroTemporalDriftResistance(String astroTemporalDriftResistance) {
        this.astroTemporalDriftResistance = astroTemporalDriftResistance;
    }

    public Double getPsionicInterferenceTolerance() {
        return psionicInterferenceTolerance;
    }

    public void setPsionicInterferenceTolerance(Double psionicInterferenceTolerance) {
        this.psionicInterferenceTolerance = psionicInterferenceTolerance;
    }

    public String getBioLuminalTransmission() {
        return bioLuminalTransmission;
    }

    public void setBioLuminalTransmission(String bioLuminalTransmission) {
        this.bioLuminalTransmission = bioLuminalTransmission;
    }

    //get property by its name, idk if we will need it, but maybe, so why not
    public String getProperty(String propertyName) {
        switch (propertyName) {
            case "QuantumCoherenceThreshold":
                return quantumCoherenceThreshold;
            case "SymbioticNetworkCompatibility":
                return symbioticNetworkCompatibility;
            case "AstroTemporalDriftResistance":
                return astroTemporalDriftResistance;
            case "PsionicInterferenceTolerance":
                return psionicInterferenceTolerance != null ? psionicInterferenceTolerance.toString() : null;
            case "BioLuminalTransmission":
                return bioLuminalTransmission;
            default:
                return null;
        }
    }

    @Override
    public String toString() {
        return String.format("Student[ID=%s, AvgGrade=%.2f, Coherence=%s, Transmission=%s]",
                studentId, calculateAverageGrade(), quantumCoherenceThreshold, bioLuminalTransmission);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        student student = (student) obj;
        return studentId.equals(student.studentId);
    }

    //so this thing is something that we use to compare to instances in a hashmap, so we will use it later to compare 2 students like a.hashcode() == b.hascode()
    @Override
    public int hashCode() {
        return studentId.hashCode();
    }
}
