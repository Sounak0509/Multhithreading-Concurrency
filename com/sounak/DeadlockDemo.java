package com.sounak;

public class DeadlockDemo {

    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    public static void thread1Task() {
        synchronized (lockA) {
            System.out.println("Thread-1 acquired Lock A");

            try {
                Thread.sleep(100);
            } catch (InterruptedException ignored) {
            }

            System.out.println("Thread-1 waiting for Lock B...");
            synchronized (lockB) {
                System.out.println("Thread-1 acquired Lock B → doing work");
            }
        }
    }

    public static void thread2Task() {
        synchronized (lockB) {
            System.out.println("Thread-2 acquired Lock B");

            try {
                Thread.sleep(100);
            } catch (InterruptedException ignored) {
            }

            System.out.println("Thread-2 waiting for Lock A...");
            synchronized (lockA) {
                System.out.println("Thread-2 acquired Lock A → doing work");
            }
        }
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(DeadlockDemo::thread1Task, "Thread-1");
        Thread t2 = new Thread(DeadlockDemo::thread2Task, "Thread-2");
        t1.start();
        t2.start();
    }
}
