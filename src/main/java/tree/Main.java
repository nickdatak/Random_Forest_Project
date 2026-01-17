package tree;

import data.DataLoader;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        String gradesPath = "src/main/resources/CurrentGrades.csv";
        String infoPath = "src/main/resources/StudentInfo.csv";

        try {
            DataLoader loader = new DataLoader(gradesPath, infoPath);

            loader.loadData();

            System.out.println("Successfully loaded data for" + loader.getTotalStudents() + " students.");
            System.out.println("Processing" + loader.getTotalCourses() + "subjects.\n");

            SubjectOrchestrator orchestrator = new SubjectOrchestrator(loader);

            System.out.println("Starting Subject-by-Subject Random Forest Analysis...");
            orchestrator.runFullAnalysis();

            System.out.println("\n Analysis Complete ");

        } catch (IOException e) {
            System.err.println("file issue " +
                    "check paths");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("fix something");
            e.printStackTrace();
        }
    }
}