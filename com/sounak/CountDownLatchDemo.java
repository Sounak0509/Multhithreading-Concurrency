package com.sounak;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchDemo {

    public static void main(String[] args) throws Exception {
        int workerCount = 3;
        CountDownLatch latch = new CountDownLatch(workerCount); // count = 3

        for (int i = 1; i <= workerCount; i++) {
            int workerId = i;
            new Thread(() -> {
                System.out.println("Worker " + workerId + " started");
                try { Thread.sleep(1000); }
                catch (InterruptedException ignored) {}
                System.out.println("Worker " + workerId + " done");
                latch.countDown();  // count - 1
            }).start();
        }

        System.out.println("Main thread waiting...");
        latch.await();             // blocks until count = 0
        System.out.println("All workers done → main proceeds ✅");
    }
}
