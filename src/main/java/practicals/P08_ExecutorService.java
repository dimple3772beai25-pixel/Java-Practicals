package practicals;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/** Labs 22-24: Submit Runnable tasks to a fixed thread pool and shut it down safely. */
public class P08_ExecutorService {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for (int task = 1; task <= 5; task++) {
            final int taskNumber = task;
            executor.submit(() -> System.out.println("Task " + taskNumber + " executed by "
                    + Thread.currentThread().getName()));
        }
        executor.shutdown();
        if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
            System.out.println("Tasks took too long; requesting shutdownNow().");
            executor.shutdownNow();
        }
        System.out.println("Executor service has been shut down.");
    }
}
