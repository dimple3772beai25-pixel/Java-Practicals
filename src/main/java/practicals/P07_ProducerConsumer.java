package practicals;

import java.util.LinkedList;
import java.util.Queue;

/** Labs 19-21: A bounded producer-consumer buffer using wait(), notifyAll(). */
public class P07_ProducerConsumer {
    static class BoundedBuffer {
        private final Queue<Integer> queue = new LinkedList<>();
        private final int capacity;
        BoundedBuffer(int capacity) { this.capacity = capacity; }

        synchronized void put(int value) throws InterruptedException {
            while (queue.size() == capacity) {
                System.out.println("Buffer full; producer is waiting.");
                wait();
            }
            queue.add(value);
            System.out.println("Produced: " + value + " | Buffer: " + queue);
            notifyAll();
        }

        synchronized int take() throws InterruptedException {
            while (queue.isEmpty()) {
                System.out.println("Buffer empty; consumer is waiting.");
                wait();
            }
            int value = queue.remove();
            System.out.println(Thread.currentThread().getName() + " consumed: " + value);
            notifyAll();
            return value;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BoundedBuffer buffer = new BoundedBuffer(2);
        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 6; i++) { buffer.put(i); Thread.sleep(150); } }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }, "Producer");
        Runnable consumerTask = () -> {
            try { for (int i = 0; i < 3; i++) { buffer.take(); Thread.sleep(250); } }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        };
        Thread consumer1 = new Thread(consumerTask, "Consumer-1");
        Thread consumer2 = new Thread(consumerTask, "Consumer-2");
        producer.start(); consumer1.start(); consumer2.start();
        producer.join(); consumer1.join(); consumer2.join();
        System.out.println("Producer and both consumers have finished.");
    }
}
