package data;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class Dataset {
    private double[][] X; // Feature Matrix
    private double[] y;   // Target Vector

    //the names mimic the conventional concepts (At least I think so hahaha)

    private List<Integer> indices;

    public Dataset(double[][] X, double[] y) {
        this.X = X;
        this.y = y;
        this.indices = new ArrayList<>();
        for (int i = 0; i < y.length; i++) indices.add(i);
    }

    public void shuffle() {
        Collections.shuffle(indices); //to avoid overfitting, since there might be something in the order of students' ids
    }

    public void split(double trainRatio, List<double[][]> outX, List<double[]> outY) {
        int trains = (int) (y.length * trainRatio);
        double[][] trainX = new double[trains][X[0].length];
        double[] trainY = new double[trains];
        double[][] testX = new double[y.length - trains][X[0].length];
        double[] testY = new double[y.length - trains];

        for (int i = 0; i < y.length; i++) {
            int originalIdx = indices.get(i);
            if (i < trains) {
                trainX[i] = X[originalIdx];
                trainY[i] = y[originalIdx];
            } else {
                testX[i - trains] = X[originalIdx];
                testY[i - trains] = y[originalIdx];
            }
        }outX.add(trainX); outX.add(testX);
        outY.add(trainY); outY.add(testY);
    }

    public void print() {

        //this is to check whether features are encoded correctly and we don't miss a bunch of student
        //is not relevant to the tree itself
        if (X.length == 0) {
            System.out.println("Dataset is empty");
            return;
        }
        System.out.println("Dataset Summary:");
        System.out.println("X shape: " + X.length + " rows x " + X[0].length + " columns");
        System.out.println("y shape: " + y.length);
        //DOUBLE CHECK THIS ALWATS HAS TO BE: 1500ish * 48ish

        for (int i = 0; i < Math.min(5, y.length); i++) {
            System.out.print("Row " + i + ": [ ");
            for (int j = 0; j < 48; j++) {
                System.out.printf("%6.2f ", X[i][j]);
            }
            System.out.printf("]-> Target: %.2f%n", y[i]);
        }
    }

    //getters for student predictor class
    public double[][] getX() {
        return X;
    }

    public double[] getY() {
        return y;
    }
}