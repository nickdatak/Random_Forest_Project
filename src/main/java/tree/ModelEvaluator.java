package tree;

public class ModelEvaluator {
    public double calculateRMSE(double[] actual, double[] predicted) {
        double sumSquaredError = 0;
        for (int i = 0; i < actual.length; i++) {
            sumSquaredError += Math.pow(actual[i] - predicted[i], 2);
        }
        return Math.sqrt(sumSquaredError / actual.length);
    }

    //formulas for both are in the group chat, also put them into the report please
    public double calculateR2(double[] actual, double[] predicted) {
        double meanActual = 0;
        for (double v : actual) meanActual += v;
        meanActual /= actual.length;
        double ssRes = 0;
        double ssTot = 0;
        for (int i = 0; i < actual.length; i++) {
            ssRes += Math.pow(actual[i] - predicted[i], 2);
            ssTot += Math.pow(actual[i] - meanActual, 2);
        }
        return 1 - (ssRes / ssTot);
    }
}
