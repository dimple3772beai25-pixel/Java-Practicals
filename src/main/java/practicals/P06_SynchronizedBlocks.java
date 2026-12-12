package practicals;

/** Labs 16-18: Protect critical sections with synchronized blocks. */
public class P06_SynchronizedBlocks {
    private int methodCounter;
    private int blockCounter;
    private final Object counterLock = new Object();

    synchronized void incrementUsingMethod() { methodCounter++; }
    void incrementUsingBlock() {
        synchronized (counterLock) { blockCounter++; }
    }

    private final Object balanceLock = new Object();
    private final Object logLock = new Object();
    private int balance = 500;

    void deposit(int amount) {
        synchronized (balanceLock) {
            balance += amount;
            System.out.println(Thread.currentThread().getName() + " deposited " + amount);
        }
    }

    void printStatement() {
        synchronized (logLock) {
            System.out.println("Statement generated for balance: " + balance);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        P06_SynchronizedBlocks account = new P06_SynchronizedBlocks();
        Thread first = new Thread(() -> {
            for (int i = 0; i < 3; i++) account.deposit(100);
        }, "Cash-Counter");
        Thread second = new Thread(() -> {
            for (int i = 0; i < 3; i++) account.deposit(50);
        }, "Online-Transfer");
        first.start(); second.start();
        first.join(); second.join();
        account.printStatement();
        System.out.println("Final balance: " + account.balance);

        Thread methodWorker = new Thread(() -> { for (int i = 0; i < 1000; i++) account.incrementUsingMethod(); });
        Thread blockWorker = new Thread(() -> { for (int i = 0; i < 1000; i++) account.incrementUsingBlock(); });
        methodWorker.start(); blockWorker.start();
        methodWorker.join(); blockWorker.join();
        System.out.println("Synchronized method counter: " + account.methodCounter);
        System.out.println("Synchronized block counter: " + account.blockCounter);
    }
}
