package practicals;

/** Labs 13-15: Show a race condition and protect a bank balance with synchronization. */
public class P05_RaceConditionAndSynchronization {
    static class Counter {
        private int value;
        void incrementWithoutLock() { value++; }
        synchronized void incrementSafely() { value++; }
        int getValue() { return value; }
    }

    static class BankAccount {
        private int balance = 1000;
        synchronized void deposit(int amount) { balance += amount; }
        synchronized void withdraw(int amount) {
            if (balance >= amount) balance -= amount;
        }
        synchronized int getBalance() { return balance; }
    }

    public static void main(String[] args) throws InterruptedException {
        Counter unsafeCounter = new Counter();
        Thread[] unsafeWorkers = new Thread[4];
        for (int i = 0; i < unsafeWorkers.length; i++) {
            unsafeWorkers[i] = new Thread(() -> {
                for (int count = 0; count < 100_000; count++) unsafeCounter.incrementWithoutLock();
            });
            unsafeWorkers[i].start();
        }
        for (Thread worker : unsafeWorkers) worker.join();
        System.out.println("Without synchronization: " + unsafeCounter.getValue() + " (expected 400000)");

        Counter safeCounter = new Counter();
        Thread[] safeWorkers = new Thread[4];
        for (int i = 0; i < safeWorkers.length; i++) {
            safeWorkers[i] = new Thread(() -> {
                for (int count = 0; count < 100_000; count++) safeCounter.incrementSafely();
            });
            safeWorkers[i].start();
        }
        for (Thread worker : safeWorkers) worker.join();
        System.out.println("With synchronized method: " + safeCounter.getValue() + " (expected 400000)");

        BankAccount account = new BankAccount();
        Runnable deposits = () -> { for (int i = 0; i < 1000; i++) account.deposit(10); };
        Runnable withdrawals = () -> { for (int i = 0; i < 1000; i++) account.withdraw(10); };
        Thread t1 = new Thread(deposits, "Depositor-1");
        Thread t2 = new Thread(deposits, "Depositor-2");
        Thread t3 = new Thread(withdrawals, "Withdrawer-1");
        Thread t4 = new Thread(withdrawals, "Withdrawer-2");
        t1.start(); t2.start(); t3.start(); t4.start();
        t1.join(); t2.join(); t3.join(); t4.join();
        System.out.println("Final balance (synchronized access): " + account.getBalance());
        System.out.println("The account methods use one monitor, so each operation is atomic.");
    }
}
