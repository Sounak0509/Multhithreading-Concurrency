package com.sounak;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedThreadPoolDemo {

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 6; i++) {
            int taskNumber = i;  // ← must copy to final local variable
            // lambda can't use i directly (not effectively final)
            executorService.submit(() -> {
                System.out.println("Task " + taskNumber +
                        " executed by → " +
                        Thread.currentThread().getName());
                try {
                    Thread.sleep(500);  // simulate work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executorService.shutdown();
    }
}