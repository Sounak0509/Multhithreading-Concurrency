package com.sounak;

import java.util.concurrent.locks.ReentrantLock;

public class DeadlockAvoidance {

    private static final ReentrantLock lockA = new ReentrantLock();
    private static final ReentrantLock lockB = new ReentrantLock();

    public static void thread1Task() {
        while (true) {
            boolean gotA = false;
            boolean gotB = false;

            try {
                gotA = lockA.tryLock();   // try acquiring Lock A
                gotB = lockB.tryLock();   // try acquiring Lock B

                if (gotA && gotB) {
                    // got both locks → safe to do work
                    System.out.println("Thread-1 acquired both locks → doing work");
                    Thread.sleep(100);
                    break;                // work done → exit loop
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                // release whatever we hold → avoid deadlock
                if (gotA) lockA.unlock();
                if (gotB) lockB.unlock();
            }

            // back off before retrying → avoid livelock
            try {
                System.out.println("Thread-1 couldn't get both locks → backing off");
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void thread2Task() {
        while (true) {
            boolean gotA = false;
            boolean gotB = false;

            try {
                gotB = lockB.tryLock();   // try acquiring Lock B first
                gotA = lockA.tryLock();   // try acquiring Lock A

                if (gotA && gotB) {
                    // got both locks → safe to do work
                    System.out.println("Thread-2 acquired both locks → doing work");
                    Thread.sleep(100);
                    break;                // work done → exit loop
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                // release whatever we hold → avoid deadlock
                if (gotA) lockA.unlock();
                if (gotB) lockB.unlock();
            }

            // back off before retrying → avoid livelock
            try {
                System.out.println("Thread-2 couldn't get both locks → backing off");
                Thread.sleep(75);         // different sleep → avoid livelock
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(DeadlockAvoidance::thread1Task, "Thread-1");
        Thread t2 = new Thread(DeadlockAvoidance::thread2Task, "Thread-2");
        t1.start();
        t2.start();
    }
}
