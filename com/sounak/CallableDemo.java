package com.sounak;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableDemo {

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(3);

        List<Future<Integer>> futures = new ArrayList<>();

        int[] numbers = {1, 2, 3, 4};
        for (int number : numbers) {
            Future<Integer> future = pool.submit(() -> {
                Thread.sleep(500);
                return number * number;
            });
            futures.add(future);
        }

        for (int i = 0; i < futures.size(); i++) {
            Integer result = futures.get(i).get();
            System.out.println("Square of " + numbers[i] + " = " + result);
        }


        pool.shutdown();
    }
}
