package com.sounak;

public class PrintEvenOdd {
    private final Object lock = new Object();
    private boolean isOdd = true; // odd goes first
    private final int limit;

    public PrintEvenOdd(int limit) {
        this.limit = limit;
    }

    public void printOdd() {
        for (int i = 1; i <= limit; i += 2) {
            synchronized (lock) {
                while (!isOdd) {          // not my turn → wait
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                System.out.println("ODD  thread: " + i);
                isOdd = false;            // flip turn
                lock.notifyAll();         // wake even thread
            }
        }
    }

    public void printEven() {
        for (int i = 2; i <= limit; i += 2) {
            synchronized (lock) {
                while (isOdd) {           // not my turn → wait
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                System.out.println("EVEN thread: " + i);
                isOdd = true;             // flip turn
                lock.notifyAll();         // wake odd thread
            }
        }
    }

    public static void main(String[] args) {
        PrintEvenOdd printer = new PrintEvenOdd(10);

        Thread t1 = new Thread(printer::printOdd, "ODD-Thread");
        Thread t2 = new Thread(printer::printEven, "EVEN-Thread");

        t1.start();
        t2.start();
    }
}
