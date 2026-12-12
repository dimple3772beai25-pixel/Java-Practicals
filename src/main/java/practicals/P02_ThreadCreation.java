package practicals;

/** Labs 4-6: Create threads by extending Thread and implementing Runnable. */
public class P02_ThreadCreation {
    static class NumberThread extends Thread {
        NumberThread() { super("Number-Thread"); }
        @Override public void run() {
            for (int number = 1; number <= 5; number++) {
                System.out.println(getName() + " -> " + number);
            }
        }
    }

    static class MessageTask implements Runnable {
        @Override public void run() {
            for (int count = 1; count <= 5; count++) {
                System.out.println(Thread.currentThread().getName() + " -> message " + count);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread first = new NumberThread();
        Thread second = new Thread(new MessageTask(), "Runnable-Thread");
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("Both worker threads have completed.");
    }
}
