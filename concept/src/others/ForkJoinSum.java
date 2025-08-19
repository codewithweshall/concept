package others;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinSum extends RecursiveTask<Long> {
    private static final int THRESHOLD = 1000;
    private long[] arrays;
    private int start, end ;

    public ForkJoinSum(long[] arrays, int start, int end) {
        this.arrays = arrays;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        System.out.println(Thread.currentThread().getName());
        if(end - start < THRESHOLD){
            long sum = 0;
            for (int i = start; i < end; i++){
                sum += arrays[i];
            }
            return sum;
        }
        else{
            int middle = (start + end) / 2;
            ForkJoinSum left = new ForkJoinSum(arrays, start, middle);
            ForkJoinSum right = new ForkJoinSum(arrays, middle, end);
            left.fork();
            long rightResult = right.compute();
            long leftResult = left.join();
            return leftResult + rightResult;
        }
    }


    public static void main(String[] args) {
        long[] numbers = new long[100_000];
        for(int i = 0 ; i < numbers.length ; i++){
            numbers[i] = i;
        }
        ForkJoinPool forkJoinPool = ForkJoinPool.commonPool();
        ForkJoinSum task = new ForkJoinSum(numbers, 0, numbers.length);
        long result = forkJoinPool.invoke(task);
        System.out.println(result);
    }


}
