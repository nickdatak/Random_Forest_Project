package tree;

import data.*;
import java.util.*;
import java.util.stream.Collectors;

public class SubjectOrchestrator {
    private DataLoader loader;
    private DatasetConverter converter = new DatasetConverter();
    private ModelEvaluator evaluator = new ModelEvaluator();

    public SubjectOrchestrator(DataLoader loader) {
        this.loader = loader;
    }

    public void runFullAnalysis() {
        List<String> subjects = loader.getCourseNames();
        List<student> allStudents = loader.getAllStudents();

        System.out.println("2 kinds of trees and their properties below:");
        System.out.println("1. Using NGs (as -1s)");
        AnalysisResult resWithNG = runAnalysisPass(allStudents, subjects, false);
        System.out.println("\n2. Not using NGs (training the tree without NG targets)");
        AnalysisResult resWithoutNG = runAnalysisPass(allStudents, subjects, true);
        System.out.println('\n');

        System.out.println("Metrics for both:");
        System.out.printf("%-25s | %-12s | %-12s%n", "Metric", "With NG", "Without NG");
        System.out.printf("%-25s | %-12.4f | %-12.4f%n", "Average R2", resWithNG.avgR2, resWithoutNG.avgR2);
        System.out.printf("%-25s | %-12.4f | %-12.4f%n", "Average RMSE", resWithNG.avgRMSE, resWithoutNG.avgRMSE);
        System.out.println('\n');
        System.out.println('\n');

    }

    private AnalysisResult runAnalysisPass(List<student> students, List<String> subjects, boolean filterNG) {
        double totalR2 = 0;
        double totalRMSE = 0;
        int count = 0;

        for (String subject : subjects) {
            List<student> currentList = students;
            if (filterNG) {
                currentList = students.stream().filter(s -> s.hasGrade(subject)).collect(Collectors.toList());
            }

            if (currentList.size() < 10) continue;

            Dataset ds = converter.convertForSubject(currentList, subject, subjects);
            ds.shuffle();
            List<double[][]> xs = new ArrayList<>();
            List<double[]> ys = new ArrayList<>();
            ds.split(0.8, xs, ys);

            RandomForestRegressor forest = new RandomForestRegressor(100, 15);
            forest.fit(xs.get(0), ys.get(0));

            double[] actual = ys.get(1);
            double[] predicted = new double[actual.length];
            for (int i = 0; i < actual.length; i++) {
                predicted[i] = forest.predict(xs.get(1)[i]);
            }

            double r2 = evaluator.calculateR2(actual, predicted);
            double rmse = evaluator.calculateRMSE(actual, predicted);

            System.out.println(subject);
            System.out.println(r2 + " " + rmse);


            if (!Double.isNaN(r2)) {
                totalR2 += r2;
                totalRMSE += rmse;
                count++;
            }
        }
        return new AnalysisResult(totalR2 / count, totalRMSE / count);
    }

    private static class AnalysisResult {
        double avgR2, avgRMSE;
        AnalysisResult(double r, double rm) { this.avgR2 = r; this.avgRMSE = rm; }
    }
}