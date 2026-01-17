package tree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;





public class RandomForestRegressor {
    private List<DecisionTreeRegressor> trees; // Storing trees here
    private int numTrees;                      // number of trees
    private int maxDepth;                      // Depth limit for each tree, we will probably use 5, but we can play around with it to check whether it overfits or not
    private int numFeaturesToConsider;         // Number of random features per split


    public RandomForestRegressor(int numTrees, int numFeaturesToConsider) {
        this.numTrees = numTrees;
        this.numFeaturesToConsider = numFeaturesToConsider;
        this.trees = new ArrayList<>();
    }


    public void fit(double[][] X, double[] y) {
        trees.clear(); //idk how it works in java exactly, but here we ensure that it's empty

        for (int i = 0; i < numTrees; i++) {
            // Bootstrapping to reduce overfittig, the approach is explained in detail in the class itself
            Bootstrapper.BootstrapResult result = Bootstrapper.sampleWithReplacement(X, y);

            double[][] bootstrapX = result.x;
            double[] bootstrapY = result.y;
            DecisionTreeRegressor tree = new DecisionTreeRegressor(numFeaturesToConsider);
            tree.train(bootstrapX, bootstrapY);
            trees.add(tree);

            //printing into console for debagging later
            //if ((i + 1) % 10 == 0) {
                //System.out.println("Trained " + (i + 1) + "trees out of" + numTrees);
            //}
        }
    }

    //here we calculate mean of the trees to deliver final predictions, so the idea is also like "Wisdom of the crowd" that is described in the project papr
    //public double predict(double[] features) {
        //double totalPrediction = 0;
        //for (DecisionTreeRegressor tree : trees) {
           // totalPrediction += tree.predict(features);
        //}
       // return totalPrediction / trees.size();
    //}


    //tryign median here to compare accuracy

    public double predict(double[] features) {
        double[] predictions = new double[trees.size()];
        for (int i = 0; i < trees.size(); i++) {
            predictions[i] = trees.get(i).predict(features);
        }
        Arrays.sort(predictions);
        int n = predictions.length;
        if (n % 2 == 1) {
            return predictions[n / 2];
        } else {
            return (predictions[n / 2 - 1] + predictions[n / 2]) / 2.0;
        }
    }
}