import java.util.concurrent.*;
public class CaseStudy32_15ParallelSum {
    public static void main(String[] args) {

        double[] list = new double[9_000_000];
        for (int i = 0; i < list.length; i++) {
            list[i] = Math.random();

        }
        System.out.println("Sum: " + parallelSum(list));
    }
    public static double parallelSum(double[] list) {
        SumTask task = new SumTask(list, 0, list.length);
        ForkJoinPool pool = new ForkJoinPool();
        return pool.invoke(task);


    }
}
    class SumTask extends RecursiveTask<Double> {

    private double list[];
    private int low;
    private int high;
    private static final int THRESHOLD = 10000;

    public SumTask(double list[], int low, int high) {
        this.low = low;
        this.high = high;
        this.list = list;
    }
    @Override
        protected Double compute() {
        if (high - low < THRESHOLD){
            double sum = 0;
            for (int i = low; i < high; i++) {
                sum += list[i];
            }
            return sum;
        } else {
            int mid = (low + high) / 2;
            SumTask left = new SumTask(list, low, mid);
            SumTask right = new SumTask(list, mid, high);
            left.fork();
            right.fork();
            return left.join() + right.join();
        }

        }

}

