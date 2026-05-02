package com.sounak;

import java.util.concurrent.*;

public class ForkJoinDemo extends RecursiveTask<Long> {

    private static final int THRESHOLD = 5;  // split if more than 5 elements
    private final int[] array;
    private final int start;
    private final int end;

    public ForkJoinDemo(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        int length = end - start;

        // base case → small enough → solve directly
        if (length <= THRESHOLD) {
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += array[i];
            }
            System.out.println(Thread.currentThread().getName() +
                    " computed sum[" + start + ".." + end + "]" +
                    " = " + sum);
            return sum;
        }

        // split into two halves → fork
        int mid = start + length / 2;

        ForkJoinDemo leftTask = new ForkJoinDemo(array, start, mid);
        ForkJoinDemo rightTask = new ForkJoinDemo(array, mid, end);

        leftTask.fork();               // submit left to pool asynchronously
        long rightResult = rightTask.compute();  // compute right in current thread
        long leftResult = leftTask.join();      // wait for left result

        return leftResult + rightResult;         // join results
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        ForkJoinPool pool = new ForkJoinPool(); // uses all CPU cores by default
        ForkJoinDemo task = new ForkJoinDemo(array, 0, array.length);

        long result = pool.invoke(task);        // invoke → fork + join
        System.out.println("Total sum = " + result);
    }
}
