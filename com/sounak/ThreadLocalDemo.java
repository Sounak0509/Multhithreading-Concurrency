package com.sounak;

public class ThreadLocalDemo {
    private static ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(() -> 0);

    public static void main(String[] args) {
        Runnable run = (() -> {
            int id = (int) Thread.currentThread().getId();
            threadLocal.set(id);
            System.out.println(Thread.currentThread().getName()
                    + " → value = " + threadLocal.get());
        });

        Thread thread1 = new Thread(run, "Thread-1");
        Thread thread2 = new Thread(run, "Thread-2");
        Thread thread3 = new Thread(run, "Thread-3");

        thread1.start();
        thread2.start();
        thread3.start();
    }
}
