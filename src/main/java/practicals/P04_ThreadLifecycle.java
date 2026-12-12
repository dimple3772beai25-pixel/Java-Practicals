package practicals;

/** Labs 10-12: Observe thread states, daemon threads and priorities. */
public class P04_ThreadLifecycle {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(700); // The worker enters TIMED_WAITING here.
                System.out.println("Worker is running its task.");
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }, "Lifecycle-Worker");

        System.out.println("Before start: " + worker.getState());
        worker.start();
        System.out.println("Immediately after start: " + worker.getState());
        Thread.sleep(100);
        System.out.println("While worker sleeps: " + worker.getState());
        Thread observer = new Thread(() -> {
            try { worker.join(); }
            catch (InterruptedException exception) { Thread.currentThread().interrupt(); }
        }, "Join-Observer");
        observer.start();
        Thread.sleep(50);
        System.out.println("Observer waiting in join(): " + observer.getState());
        worker.join();
        observer.join();
        System.out.println("After completion: " + worker.getState());

        Thread daemon = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try { Thread.sleep(200); }
                catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Background-Daemon");
        daemon.setDaemon(true); // Set daemon status before start().
        daemon.setPriority(Thread.MIN_PRIORITY);
        System.out.println("Daemon flag: " + daemon.isDaemon());
        System.out.println("Daemon priority: " + daemon.getPriority());
        daemon.start();
        daemon.interrupt();
        daemon.join();
    }
}
