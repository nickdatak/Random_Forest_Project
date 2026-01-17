package tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


//I wrote comments here since recursion is tough u know

public class DecisionTreeRegressor {
    private Node root;
    private final int maxDepth = 10;
    private final int minSamplesSplit = 10;
    private final int numFeaturesToConsider;

    public DecisionTreeRegressor(int numFeaturesToConsider) {
        this.numFeaturesToConsider = numFeaturesToConsider;
    }

    public void train(double[][] X, double[] y) {
        this.root = buildTree(X, y, 0);
    }//starts recursive function using buildtree method


    private Node buildTree(double[][] X, double[] y, int currentDepth) { //the recursive function i mentioned 5 lines above, look there
        int numSamples = y.length;
        if (currentDepth >= maxDepth || numSamples < minSamplesSplit) {
            return new Node(calculateMean(y)); } //exit condition for the recursion

        List<Integer> featureIndices = getRandomFeatureIndices(X[0].length);
        double bestMse = 1000000000;
        int bestFeature = -1;
        double bestValue = Double.NaN;

        for (int featureIdx : featureIndices) {
            double[] thresholds = getUniqueValues(X, featureIdx);
            for (double threshold : thresholds) {
                double currentMse = calculateSplitMSE(X, y, featureIdx, threshold);
                if (currentMse < bestMse) {bestMse = currentMse;
                    bestFeature = featureIdx;
                    bestValue = threshold;
                }}}
        if (bestFeature == -1) {
            return new Node(calculateMean(y));}
        Node node = new Node(bestFeature, bestValue);
        List<Integer> leftIndices = new ArrayList<>();
        List<Integer> rightIndices = new ArrayList<>();

        for (int i = 0; i < numSamples; i++) {
            if (X[i][bestFeature] <= bestValue) leftIndices.add(i);
            else rightIndices.add(i);
        }

        node.setLeft(buildTree(subsetX(X, leftIndices), subsetY(y, leftIndices), currentDepth + 1));
        node.setRight(buildTree(subsetX(X, rightIndices), subsetY(y, rightIndices), currentDepth + 1));

        return node;
    }

    //based on the specific student's features we run through a tree and get his values
    public double predict(double[] features) {
        Node current = root;
        while (!current.isLeaf()) {
            if (features[current.getSplitFeatureIndex()] <= current.getSplitValue()) {
                current = current.getLeft();
            } else {
                current = current.getRight();
            }
        }
        return current.getLeafValue();
    }


    //I put good-looking full formula into the group chat, so here we just calculate MSEs for left and right
    private double calculateSplitMSE(double[][] X, double[] y, int featureIdx, double threshold) {
        List<Double> left = new ArrayList<>();
        List<Double> right = new ArrayList<>();

        for (int i = 0; i < y.length; i++) {
            if (X[i][featureIdx] <= threshold) left.add(y[i]);
            else right.add(y[i]);
        }

        if (left.isEmpty() || right.isEmpty()) return Double.MAX_VALUE;

        double leftMse = calculateMSE(listToArray(left));
        double rightMse = calculateMSE(listToArray(right));


        return (left.size() * leftMse + right.size() * rightMse) / y.length;
    }

    //helper moethods

    private double calculateMSE(double[] values) {

            if (values == null) {
                return 0.0;
            }
            //calc average
            double sum = 0.0;
            for (double val: values){
                sum += val;
            }
            double mean = sum / values.length;

            //calc the sum of the seq of the difference between the val - mean
            double seqSum = 0.0;
            for(double val: values){
                double diff = val - mean;
                seqSum += diff * diff;
            }
            return seqSum / values.length;

    }



    private double calculateMean(double[] values) {
        double sum = 0;
        for (double v : values) sum += v;
        return sum / values.length;
    }





    //we set number of features to consider when we run a tree, so basically here we randomly choose columns for the tree
    // this is a crucial thing for the random forest in the future
    //in case we want to build a single decision tree later for the whole dataset instead of a forest, we just set the number of features equal to the size of the dataset
    private List<Integer> getRandomFeatureIndices(int total) {
        List<Integer> indices = new ArrayList<>();
        Random rand = new Random();
        while (indices.size() < numFeaturesToConsider) {
            int idx = rand.nextInt(total);
            if (!indices.contains(idx)) indices.add(idx);
        }
        return indices;
    }

    private double[] getUniqueValues(double[][] X, int col) {
        return java.util.Arrays.stream(X).mapToDouble(row -> row[col]).distinct().toArray();
    }

    private double[][] subsetX(double[][] X, List<Integer> indices) {
        double[][] sub = new double[indices.size()][X[0].length];
        for (int i = 0; i < indices.size(); i++) sub[i] = X[indices.get(i)];
        return sub;
    }

    private double[] subsetY(double[] y, List<Integer> indices) {
        return indices.stream().mapToDouble(i -> y[i]).toArray();
    }

    private double[] listToArray(List<Double> list) {
        return list.stream().mapToDouble(Double::doubleValue).toArray();
    }
}
