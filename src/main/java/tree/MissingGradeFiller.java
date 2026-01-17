package tree;

public class MissingGradeFiller {
    public static boolean subjectHasMissing(double[][] grades, int col) {
        for (int i = 0; i < grades.length; i++) {
            if (grades[i][col] == -1) {
                return true;
            }
        }
        return false;
    }

    public static boolean subjectHasAnyNonMissing(double[][] grades, int col) {
        for (int i = 0; i < grades.length; i++) {
            if (grades[i][col] != -1) {
                return true;
            }
        }
        return false;
    }

    public static double averageSignedDifference(double[][] gradGrades, int missingCol, int partnerCol) {
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < gradGrades.length; i++) {
            double a = gradGrades[i][missingCol];
            double b = gradGrades[i][partnerCol];
            if (a != -1 && b != -1) {
                sum += a - b;
                count++;
            }
        }
        if (count == 0) return 0.0;
        return sum / count;
    }

    public static int bestPartnerCosine(double[][] currentGrades, int missingCol, String[] courseNames) {
        int n = courseNames.length;
        double maxSim = -1;
        int bestPartner = -1;
        for (int j = 0; j < n; j++) {
            if (j == missingCol) continue;
            if (!subjectHasAnyNonMissing(currentGrades, j)) continue;
            double sim = cosineSimilarity(currentGrades, missingCol, j);
            if (sim > maxSim) {
                maxSim = sim;
                bestPartner = j;
            }
        }
        return bestPartner;
    }

    public static int bestPartnerEuclidean(double[][] currentGrades, int missingCol, String[] courseNames) {
        int n = courseNames.length;
        double minDist = Double.MAX_VALUE;
        int bestPartner = -1;
        for (int j = 0; j < n; j++) {
            if (j == missingCol) continue;
            if (!subjectHasAnyNonMissing(currentGrades, j)) continue;
            double dist = euclideanDistanceBetweenCourses(currentGrades, missingCol, j, currentGrades.length);
            if (dist < minDist) {
                minDist = dist;
                bestPartner = j;
            }
        }
        return bestPartner;
    }

    public static void fillMissingSubjectUsingPartner(double[][] currentGrades, double[][] gradGrades, int missingCol, int partnerCol) {
        double avgDiff = averageSignedDifference(gradGrades, missingCol, partnerCol);
        for (int i = 0; i < currentGrades.length; i++) {
            if (currentGrades[i][missingCol] == -1 && currentGrades[i][partnerCol] != -1) {
                currentGrades[i][missingCol] = currentGrades[i][partnerCol] + avgDiff;
            }
        }
    }

    public static void fillAllMissingSubjectsCosine(double[][] currentGrades, double[][] gradGrades, String[] courseNames) {
        int n = courseNames.length;
        for (int col = 0; col < n; col++) {
            if (subjectHasMissing(currentGrades, col)) {
                int partner = bestPartnerCosine(currentGrades, col, courseNames);
                if (partner != -1) {
                    fillMissingSubjectUsingPartner(currentGrades, gradGrades, col, partner);
                }
            }
        }
    }

    public static void fillAllMissingSubjectsEuclidean(double[][] currentGrades, double[][] gradGrades, String[] courseNames) {
        int n = courseNames.length;
        for (int col = 0; col < n; col++) {
            if (subjectHasMissing(currentGrades, col)) {
                int partner = bestPartnerEuclidean(currentGrades, col, courseNames);
                if (partner != -1) {
                    fillMissingSubjectUsingPartner(currentGrades, gradGrades, col, partner);
                }
            }
        }
    }



    public static double cosineSimilarity(double[][] grades, int subjA, int subjB) {
        double dot = 0.0, normA = 0.0, normB = 0.0; //values from the formula
        for (int i = 0; i < grades.length; i++) {
            double a = grades[i][subjA];
            double b = grades[i][subjB];
            if (a == -1 || b == -1) continue; // skipping NG
            dot += a * b;
            normA += a * a;
            normB += b * b;
        }
        if (normA == 0 || normB == 0) return -1;
        return dot / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    public static double euclideanDistanceBetweenCourses(double[][] grades, int colA, int colB, int numStudents) {

        double sum = 0.0;
        double distance = 0.0;
        for (int i = 0; i < numStudents; i++) {
            double a = grades[i][colA];
            double b = grades[i][colB];
            if (a == -1 || b == -1) continue; //skipping NG
            sum += Math.pow(a - b, 2); // formula for euclidean distance
        }
        distance = Math.sqrt(sum);
        return distance;
    }

    // Build a grades matrix (rows: students, cols: courses) with -1 for missing
    public static double[][] buildCurrentGradesMatrix(java.util.List<data.student> students, java.util.List<String> courseNames) {
        int rows = students.size();
        int cols = courseNames.size();
        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            data.student s = students.get(i);
            for (int j = 0; j < cols; j++) {
                String course = courseNames.get(j);
                Double g = s.getGrade(course);
                matrix[i][j] = (g == null) ? -1.0 : g;
            }
        }
        return matrix;
    }

    // Write back filled grades from matrix into student objects (only where previously missing)
    public static void writeBackFilledGrades(double[][] filledMatrix, java.util.List<data.student> students, java.util.List<String> courseNames) {
        int row = students.size();
        int cols = courseNames.size();
        for (int i = 0; i < row; i++) {
            data.student s = students.get(i);
            for (int j = 0; j < cols; j++) {
                String course = courseNames.get(j);
                Double original = s.getGrade(course);
                double filled = filledMatrix[i][j];
                if (original == null && filled  != -1.0) {
                    s.addGrade(course, filled);
                }}
        }
       }
}