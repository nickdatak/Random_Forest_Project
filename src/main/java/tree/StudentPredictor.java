package tree;

import data.*;
import java.util.*;
import java.util.stream.Collectors;

public class StudentPredictor {
    private DataLoader loader;
    private DatasetConverter converter = new DatasetConverter();

    public StudentPredictor(DataLoader loader) {
        this.loader = loader;
    }

    public static void main(String[] args) {
        String gradesPath = "src/main/resources/CurrentGrades.csv";
        String infoPath = "src/main/resources/StudentInfo.csv";

        try {
            DataLoader loader = new DataLoader(gradesPath, infoPath);
            loader.loadData();

            StudentPredictor predictor = new StudentPredictor(loader);

            // Change these to make predictions for different students
            String testId = "313734";
            String testSubject = "Photonic Computing";

            predictor.predictForStudent(testId, testSubject);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void predictForStudent(String studentId, String targetSubject) {
        List<student> allStudents = loader.getAllStudents();
        List<String> subjects = loader.getCourseNames();

        // Find the specific student
        student targetStudent = allStudents.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);

        if (targetStudent == null) {
            System.out.println("Error: Student ID " + studentId + " not found.");
            return;
        }

        System.out.println("prediction for students " + studentId);
        System.out.println("subject we predict: " + targetSubject);
        try {
            // We assume here NG is a fail grade
            double pass1Pred = runSinglePrediction(allStudents, subjects, targetSubject, targetStudent, false);

            // We assume NG is just a grade for a course we have not taken yet
            double pass2Pred = runSinglePrediction(allStudents, subjects, targetSubject, targetStudent, true);

            System.out.printf("Prediction 1:  %.2f%n", pass1Pred);
            System.out.printf("Prediction 2:    %.2f%n", pass2Pred);
        } catch (Exception e) {
            System.out.println("\nForest predictions failed due to missing grades. Filling missing grades using the second model and retrying...\n");

            // Load graduate grades for reference
            try {
                DataLoader gradLoader = new DataLoader("src/main/resources/GraduateGrades.csv", "src/main/resources/StudentInfo.csv");
                gradLoader.loadData();

                // Fill missing grades for all students
                double[][] currentGrades = MissingGradeFiller.buildCurrentGradesMatrix(allStudents, subjects);
                double[][] gradGrades = MissingGradeFiller.buildCurrentGradesMatrix(gradLoader.getAllStudents(), subjects);
                String[] courseNamesArray = subjects.toArray(new String[0]);

                MissingGradeFiller.fillAllMissingSubjectsCosine(currentGrades, gradGrades, courseNamesArray);
                MissingGradeFiller.fillAllMissingSubjectsEuclidean(currentGrades, gradGrades, courseNamesArray);
                MissingGradeFiller.writeBackFilledGrades(currentGrades, allStudents, subjects);

                // Retry predictions with filled data
                double pass1Pred = runSinglePrediction(allStudents, subjects, targetSubject, targetStudent, false);
                double pass2Pred = runSinglePrediction(allStudents, subjects, targetSubject, targetStudent, true);

                System.out.printf("Prediction (with filled grades):  %.2f%n", pass1Pred);
            } catch (Exception e2) {
                System.err.println("Error: Could not fill missing grades and retry prediction.");
                e2.printStackTrace();
            }}}

    private double runSinglePrediction(List<student> allStudents, List<String> subjects,
                                       String targetSubject, student targetStudent, boolean filterNG) {

        List<student> trainingList = allStudents;
        if (filterNG) {
            trainingList = allStudents.stream()
                    .filter(s -> s.hasGrade(targetSubject))
                    .collect(Collectors.toList());
        }

        Dataset trainingDs = converter.convertForSubject(trainingList, targetSubject, subjects);
        RandomForestRegressor forest = new RandomForestRegressor(100, 15);
        forest.fit(trainingDs.getX(), trainingDs.getY());

        Dataset singleDs = converter.convertForSubject(Collections.singletonList(targetStudent), targetSubject, subjects);
        return forest.predict(singleDs.getX()[0]);
    }
}