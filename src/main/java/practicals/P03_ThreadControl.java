package practicals;

/** Labs 7-9: sleep(), join() and interrupt(). */
public class P03_ThreadControl {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Worker step " + i);
                    Thread.sleep(400);
                }
            } catch (InterruptedException exception) {
                System.out.println("Worker was interrupted while sleeping.");
                Thread.currentThread().interrupt();
            }
        }, "Worker");

        worker.start();
        Thread.sleep(850);
        System.out.println("Main thread requests an interruption.");
        worker.interrupt();
        worker.join();
        System.out.println("Main thread continues after join().");
    }
}
