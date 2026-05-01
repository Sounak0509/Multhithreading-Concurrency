package com.sounak;

import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class BoundedBlockingQueue<T> {

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition producerWaitingRoom = lock.newCondition();
    private final Condition consumerWaitingRoom = lock.newCondition();

    private final LinkedList<T> queue = new LinkedList<>();
    private final int capacity;

    public BoundedBlockingQueue(int capacity) {
        this.capacity = capacity;
    }

    public void put(T item) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {  // queue full → wait
                producerWaitingRoom.await();                // releases lock, parks producer
            }
            queue.addLast(item);
            System.out.println("Produced: " + item + " | Queue: " + queue);
            consumerWaitingRoom.signal();                  // wake up a waiting consumer
        } finally {
            lock.unlock();
        }
    }

    public void take() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {           // queue empty → wait
                consumerWaitingRoom.await();               // releases lock, parks consumer
            }
            T item = queue.removeFirst();
            System.out.println("Consumed: " + item + " | Queue: " + queue);
            producerWaitingRoom.signal();                   // wake up a waiting producer
        } finally {
            lock.unlock();
        }
    }

    // Test
    public static void main(String[] args) {
        BoundedBlockingQueue<Integer> q = new BoundedBlockingQueue<>(3);

        // Producer thread
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 6; i++) {
                try {
                    q.put(i);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 6; i++) {
                try {
                    q.take();
                    Thread.sleep(300);          // slower than producer
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        producer.start();
        consumer.start();
    }
}
