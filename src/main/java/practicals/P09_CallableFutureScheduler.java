package practicals;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/** Labs 25-27: Callable results, Future status and a scheduled task. */
public class P09_CallableFutureScheduler {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        Callable<Integer> square = () -> 12 * 12;
        Callable<Integer> factorial = () -> {
            int result = 1;
            for (int i = 1; i <= 5; i++) result *= i;
            return result;
        };
        Callable<Integer> sum = () -> 10 + 20 + 30;
        Future<Integer> squareResult = pool.submit(square);
        Future<Integer> factorialResult = pool.submit(factorial);
        Future<Integer> sumResult = pool.submit(sum);
        System.out.println("Square task done? " + squareResult.isDone());
        System.out.println("Square result: " + squareResult.get());
        System.out.println("Factorial result: " + factorialResult.get());
        System.out.println("Sum result: " + sumResult.get());
        pool.shutdown();

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.schedule(() -> System.out.println("Scheduled reminder executed."), 1, TimeUnit.SECONDS);
        scheduler.shutdown();
        scheduler.awaitTermination(3, TimeUnit.SECONDS);
    }
}
