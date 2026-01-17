package data;

import java.util.*;

public class DatasetConverter {

    public Dataset convertForSubject(List<student> students, String targetSubject, List<String> allCourses) {
        int rowCount = students.size();
        int colCount = allCourses.size() + 12; //grades in other courses + student properties using one hot encoding (we explained it in the report)

        double[][] X = new double[rowCount][colCount];
        double[] y = new double[rowCount];

        for (int i = 0; i < rowCount; i++) {
            student s = students.get(i);

            //we make NGs -1, since for the tree it is not gonna affect anything
            y[i] = (s.getGrade(targetSubject) == null) ? -1.0 : s.getGrade(targetSubject);

            int idx = 0;
            for (String course : allCourses) {
                if (!course.equals(targetSubject)) {
                    Double g = s.getGrade(course);
                    X[i][idx++] = (g == null) ? -1.0 : g;
                }
            }

            //5 columns each one for each property here
            String q = s.getQuantumCoherenceThreshold();
            X[i][idx++] = "Chaotic".equals(q) ? 1.0 : 0.0;
            X[i][idx++] = "Coherent".equals(q) ? 1.0 : 0.0;
            X[i][idx++] = "Fractured".equals(q) ? 1.0 : 0.0;
            X[i][idx++] = "Resonant".equals(q) ? 1.0 : 0.0;
            X[i][idx++] = "Stable".equals(q) ? 1.0 : 0.0;

            //basic datacleaning
            X[i][idx++] = "Harmonized".equalsIgnoreCase(s.getSymbioticNetworkCompatibility()) ? 1.0 : 0.0;
            X[i][idx++] = cleanAstroDrift(s.getAstroTemporalDriftResistance());
            X[i][idx++] = (s.getPsionicInterferenceTolerance() != null) ? s.getPsionicInterferenceTolerance() : 0.0;

            //5 columns each one for each property here
            String b = s.getBioLuminalTransmission() != null ? s.getBioLuminalTransmission().trim() : "";
            X[i][idx++] = "Crimson".equals(b) ? 1.0 : 0.0;
            X[i][idx++] = "Silver".equals(b) ? 1.0 : 0.0;
            X[i][idx++] = "Turquiose".equals(b) ? 1.0 : 0.0;
            X[i][idx++] = "Violet".equals(b) ? 1.0 : 0.0;
            X[i][idx++] = "White-Blue".equals(b) ? 1.0 : 0.0;
        }
        return new Dataset(X, y);
    }

    private double cleanAstroDrift(String s) {
        if (s == null) return 0.0;
        String cleaned = s.replace(" ns/mc", "").trim();
        try { return Double.parseDouble(cleaned); } catch (Exception e) { return 0.0; }
    }
}