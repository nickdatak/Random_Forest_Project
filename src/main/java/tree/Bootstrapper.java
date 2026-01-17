package tree;

import java.util.Random;

public class Bootstrapper {
    private static final Random random = new Random();

    public static BootstrapResult sampleWithReplacement(double[][] x, double[] y) {
        int n = x.length;
        int m = x[0].length;
        double[][] bootstrappedX = new double[n][m];
        double[] bootstrappedY = new double[n];

        //the idea is, that we pick random rows and according to some mathematical law (I think the law of big numbers), in 100
        //different trees dataset are gonna be on average the same as the original, this way we prevent overfitting
        for (int i = 0; i < n; i++) {
            int randomIndex = random.nextInt(n);
            System.arraycopy(x[randomIndex], 0, bootstrappedX[i], 0, m);
            bootstrappedY[i] = y[randomIndex];
        }
        return new BootstrapResult(bootstrappedX, bootstrappedY);
    }
    public static class BootstrapResult {
        //getting new dataset
        public final double[][] x;
        public final double[] y;
        public BootstrapResult(double[][] x, double[] y) {
            this.x = x;
            this.y = y;
        }
    }
}